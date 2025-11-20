# Monitoring Energy (Spring Boot)

Projeto de exemplo para o exercício SOA - Monitoramento de Energia.

Resumo rápido:
- Linguagem: Java 17+ (verificar o `pom.xml`)
- Framework: Spring Boot
- Persistência: Spring Data JPA (MySQL)
- Segurança: Spring Security + JWT (stateless)

Principais artefatos implementados:
- Entities: `User`, `Reading` (em `domain`).
- Enums: `Role` (ROLE_USER, ROLE_ADMIN).
- Value Object (VO): `ReadingValue` (em `domain.vo`) — utilizado ao criar leituras para validar invariantes (não-nulo, positivo).
- Controllers: `AuthController`, `ReadingController`.
- DTOs: `AuthRequest`, `AuthResponse`, `ReadingCreateDTO`, `ReadingDTO`.
- Tratamento global de exceções: `GlobalExceptionHandler` (`@RestControllerAdvice`).
- Segurança: `SecurityConfig`, `JwtUtils`, `JwtAuthenticationFilter`.

Como rodar localmente

1) Compilar com Maven (no Windows PowerShell):

```powershell
mvn clean package -DskipTests
```

2) Rodar via Docker Compose (recomendado — levanta a API e o MySQL):

```powershell
docker compose up --build
```

Observação: se você não tiver o Maven instalado localmente, pode executar diretamente a aplicação pela sua IDE (Ex.: IntelliJ/STS) carregando o projeto Maven.

Configuração importante
- O segredo do JWT está em `app.jwt.secret` no `src/main/resources/application.yml`; NÃO use o valor padrão em produção. Recomenda-se fornecer via variável de ambiente ou secret manager no ambiente de deploy.

Endpoints e exemplos

- Registro (somente para testes):
	- POST /auth/register
	- Body JSON: { "username": "usuario", "password": "senha" }

- Login (gera token):
	- POST /auth/login
	- Body JSON: { "username": "usuario", "password": "senha" }
	- Resposta: { "token": "<JWT>" }

- Listar leituras (protegido):
	- GET /monitor/readings
	- Header: Authorization: Bearer <JWT>

- Criar leitura (protegido):
	- POST /monitor/readings
	- Body JSON: { "value": 12.5 }
	- Header: Authorization: Bearer <JWT>

Exemplos detalhados (PowerShell e curl)

PowerShell (Windows PowerShell 5.1+):

```powershell
# Registrar (apenas para testes)
$regBody = @{ username = 'user1'; password = 'pass1' } | ConvertTo-Json
Invoke-RestMethod -Method POST -Uri http://localhost:8080/auth/register -Body $regBody -ContentType 'application/json'

# Login -> obter token
$loginBody = @{ username = 'user1'; password = 'pass1' } | ConvertTo-Json
$login = Invoke-RestMethod -Method POST -Uri http://localhost:8080/auth/login -Body $loginBody -ContentType 'application/json'
$token = $login.token

# Usar token para listar leituras
Invoke-RestMethod -Method GET -Uri http://localhost:8080/monitor/readings -Headers @{ Authorization = "Bearer $token" } -ContentType 'application/json'

# Criar nova leitura
$readingBody = @{ value = 12.5 } | ConvertTo-Json
Invoke-RestMethod -Method POST -Uri http://localhost:8080/monitor/readings -Body $readingBody -Headers @{ Authorization = "Bearer $token" } -ContentType 'application/json'
```

cURL (Linux/Mac/Windows WSL / Git Bash):

```bash
# Registrar
curl -s -X POST http://localhost:8080/auth/register -H "Content-Type: application/json" -d '{"username":"user1","password":"pass1"}'

# Login (obter token usando jq para extrair o valor)
TOKEN=$(curl -s -X POST http://localhost:8080/auth/login -H "Content-Type: application/json" -d '{"username":"user1","password":"pass1"}' | jq -r '.token')
echo "Token: $TOKEN"

# Listar leituras
curl -s -X GET http://localhost:8080/monitor/readings -H "Authorization: Bearer $TOKEN"

# Criar leitura
curl -s -X POST http://localhost:8080/monitor/readings -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" -d '{"value":12.5}'
```

Observações:
- Se estiver rodando a API via Docker Compose, o host `localhost:8080` deve funcionar quando você executar os comandos na máquina host. Se executar dentro de um container ou WSL, ajuste o host/porta conforme necessário.
- Os exemplos usam o endpoint base sem prefixos adicionais. Se você executar a aplicação por dentro de algum contexto (reverse proxy ou path base), adapte as URLs.
- O exemplo cURL usa `jq` para extrair a propriedade `token`; se não tiver `jq`, capture a saída inteira e extraia manualmente.


Notas técnicas e boas práticas
- O projeto usa política STATELESS (`SessionCreationPolicy.STATELESS`) e valida JWT em `JwtAuthenticationFilter`.
- Roles são armazenadas em `User.roles` e propagadas no token via claim `roles`.
- Adicione testes automatizados para maior robustez (recomendado: um teste de login que gere token e um teste de integração para endpoint protegido).
- Foi adicionado o Value Object `ReadingValue` para satisfazer o requisito de VO (valida não-nulo e positivo em tempo de construção).

Checklist de entrega (faça antes de enviar o link do GitHub):
- [ ] Adicionar nomes dos integrantes (máx 3) nesta seção.
- [ ] Tornar o repositório público no GitHub e colar o link na entrega do Teams.
- [ ] Garantir que o `app.jwt.secret` não esteja com valor padrão em ambientes públicos.

Integrantes (preencher):
- Eduardo de Oliveira Nistal RM 94524
- Enzo Sartorelli RM 94618

Link do repositório GitHub (colocar aqui antes da entrega):
- https://github.com/<seu-org>/<repo>
