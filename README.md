### 📌 **Explicação das Camadas na sua Arquitetura Clean**

Explicação breve de como este proeto segue a **Clean Architecture**, separando as responsabilidades em **4 camadas principais**:

---

## **1️⃣ Application (Regras de Caso de Uso / Serviço)**
📌 **O que é?**  
Essa camada contém **lógica de aplicação**, ou seja, **regras de negócio específicas** para cada funcionalidade.  
Ela serve como um intermediário entre a **domain** e as camadas externas (**presentation** e **infrastructure**).

📂 **No seu projeto:**
```plaintext
┃ ┃ ┃ ┃ ┃   ┣ application/
┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ dto/
┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ service/
┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ util/
```
📌 **O que está dentro?**
- **`dto/`** → Objetos que transportam dados entre camadas (ex: `PedidoResponse`, `LoginRequest`).
- **`service/`** → Serviços que aplicam regras de negócio. Exemplo:
    - `AtendenteServiceImpl.java` → Lida com a lógica de cadastro, busca, etc.
- **`util/`** → Classes auxiliares, como `Utils.java`.

🔹 **Exemplo de Service (Application Layer)**
```java 
// Vamos alinhar se é necessário manter esses exemplos? Estou mantendo eles aqui para te explicar fofy
@Service
@RequiredArgsConstructor
public class AtendenteServiceImpl implements AtendenteService {
    private final AtendenteRepository atendenteRepository;

    public Atendente criarAtendente(AtendenteRegistrationRequest request) {
        if (atendenteRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EntityAlreadyExistsException("Atendente já cadastrado");
        }
        return atendenteRepository.save(new Atendente(request));
    }
}
```
➡️ **Ela recebe um DTO (`AtendenteRegistrationRequest`) e faz a lógica de cadastro.**

---

## **2️⃣ Domain (Regras de Negócio Puras)**
📌 **O que é?**  
A camada **mais importante**, onde ficam as **entidades principais e regras de negócio puras**.  
Ela **não pode depender de nenhuma outra camada**, garantindo **isolamento**.

📂 **No seu projeto:**
```plaintext
┃ ┃ ┃ ┃ ┃   ┣ domain/
┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ entity/
┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ enums/
┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ repository/
```
📌 **O que está dentro?**
- **`entity/`** → As entidades do sistema (`Atendente.java`, `Pedido.java`).
- **`enums/`** → Enumerações (ex: `Status.java`, `Categoria.java`).
- **`repository/`** → Interfaces de repositório (ex: `AtendenteRepository.java`).

🔹 **Exemplo de Entidade (`domain/entity`)**
```java
@Entity
public class Atendente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;

    public Atendente(AtendenteRegistrationRequest request) {
        this.nome = request.getNome();
        this.email = request.getEmail();
    }
}
```
➡️ **Uma entidade pura, que não depende de nenhuma camada externa.**

🔹 **Exemplo de Repositório (`domain/repository`)**
```java
public interface AtendenteRepository {
    Optional<Atendente> findByEmail(String email);
    Atendente save(Atendente atendente);
}
```
➡️ **Uma interface pura que será implementada na infraestrutura.**

---

## **3️⃣ Infrastructure (Implementações Externas)**
📌 **O que é?**  
Contém **implementações técnicas** da aplicação, como persistência no banco de dados, mapeamento de entidades e integrações externas.

📂 **No seu projeto:**
```plaintext
┃ ┃ ┃ ┃ ┃   ┣ infrastructure/
┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ repository/
┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ mapper/
```
📌 **O que está dentro?**
- **`repository/`** → Implementações dos repositórios (`AtendenteRepositoryImpl.java`, `JpaUsuarioRepository.java`).
- **`mapper/`** → Conversores entre entidades e DTOs (`PedidoMapper.java`).

🔹 **Exemplo de Implementação de Repositório (`infrastructure/repository`)**
```java
@Repository
@RequiredArgsConstructor
public class AtendenteRepositoryImpl implements AtendenteRepository {
    private final JpaUsuarioRepository jpaUsuarioRepository;

    @Override
    public Optional<Atendente> findByEmail(String email) {
        return jpaUsuarioRepository.findByEmail(email);
    }

    @Override
    public Atendente save(Atendente atendente) {
        return jpaUsuarioRepository.save(atendente);
    }
}
```
➡️ **Essa classe conecta a camada `domain/repository` com o banco de dados via `JpaUsuarioRepository`.**

🔹 **Exemplo de `JpaUsuarioRepository` (Spring Data JPA)**
```java
@Repository
public interface JpaUsuarioRepository extends CrudRepository<Atendente, Long> {
    Optional<Atendente> findByEmail(String email);
}
```
➡️ **O Spring Data JPA cria automaticamente a implementação dessa interface.**

---

## **4️⃣ Presentation (Interface com o Mundo Externo)**
📌 **O que é?**  
Essa camada **expõe os endpoints da API** e recebe requisições HTTP.

📂 **No seu projeto:**
```plaintext
┃ ┃ ┃ ┃ ┃   ┣ presentation/
┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ controller/
```
📌 **O que está dentro?**
- **`controller/`** → Controladores que lidam com requisições HTTP (`PedidoController.java`, `PratoController.java`).

🔹 **Exemplo de Controller (`presentation/controller`)**
```java
@RestController
@RequestMapping("/atendentes")
@RequiredArgsConstructor
public class AtendenteController {
    private final AtendenteService atendenteService;

    @PostMapping
    public ResponseEntity<Atendente> criarAtendente(@RequestBody AtendenteRegistrationRequest request) {
        return ResponseEntity.ok(atendenteService.criarAtendente(request));
    }
}
```
➡️ **Recebe uma requisição HTTP, chama o serviço (`application/service`) e retorna a resposta.**

---

### 🚀 **Resumo Final**
| Camada | Responsabilidade | No seu projeto |
|--------|-----------------|---------------|
| **Presentation** | Controladores que lidam com requisições HTTP | `presentation/controller/AtendenteController.java` |
| **Application** | Regras de negócio e serviços | `application/service/AtendenteServiceImpl.java` |
| **Domain** | Entidades e lógica de negócio pura | `domain/entity/Atendente.java` e `domain/repository/AtendenteRepository.java` |
| **Infrastructure** | Implementações técnicas (banco de dados, APIs externas) | `infrastructure/repository/AtendenteRepositoryImpl.java` |

---
Na Arquitetura Limpa, o fluxo entre as camadas e a razão pela qual o *domain* não é a camada final tem a ver com a separação de responsabilidades e com o princípio da *dependência invertida*.

### Visão do fluxo:

1. **Presentation**: Recebe as requisições HTTP, e é onde estão os controladores que lidam com o tráfego de entrada. Aqui, o controlador não deveria ter a lógica de negócio, mas sim depender de um serviço na camada *application* (como você já fez com a interface `AtendenteService`). O controller simplesmente delega para a camada de aplicação.

2. **Application**: Esta camada contém a lógica de negócio e as regras do sistema. Ela deve conhecer as interfaces definidas na camada *domain*, mas não as implementações concretas. Ela depende de interfaces definidas no *domain* para realizar operações, como `AtendenteRepository`.

3. **Domain**: Aqui, você define apenas as interfaces dos repositórios e outras regras de negócio específicas. O *domain* nunca depende de detalhes de implementação de banco ou frameworks como o Spring. Ele é totalmente abstrato, visando representar as entidades e comportamentos do seu sistema de forma pura. O *domain* é como um contrato que as outras camadas precisam seguir.

4. **Infrastructure**: Esta camada implementa as interfaces definidas no *domain*. Aqui, você lida com as interações reais com o banco de dados, APIs externas, e outros detalhes técnicos. Como o Spring injeta as dependências na camada *application*, a *infrastructure* fornece a implementação concreta das interfaces do *domain* (ex: `AtendenteRepositoryImpl` que interage com o banco de dados).

### Por que o *domain* não é a última camada?

O *domain* é colocado antes de *infrastructure* para garantir que o sistema seja agnóstico a detalhes técnicos. O *domain* contém apenas as regras essenciais e contratos do sistema, sem saber como as coisas são implementadas (sem dependências externas). Dessa forma, se você precisar mudar a tecnologia de persistência (de um banco relacional para NoSQL, por exemplo), ou até mesmo mudar o framework, isso não afetará as camadas superiores, já que elas só se comunicam com o *domain* através de interfaces.

**Recapitulando seu fluxo**:

1. O controlador (presentation) chama o serviço (application), que contém as regras de negócio.
2. O serviço usa interfaces do *domain* (ex: `AtendenteRepository`), mas não depende de implementações concretas.
3. A camada de *infrastructure* fornece a implementação concreta do repositório (ex: `AtendenteRepositoryImpl`), utilizando o banco de dados real.

### Dicas:

- **Evite** a camada *application* depender diretamente de implementações do banco de dados. Ela deve depender apenas de interfaces do *domain*.
- A camada *infrastructure* deve ser a única a conhecer detalhes de banco de dados, frameworks, etc.
- O *domain* é o núcleo da sua aplicação. Ele deve ser o mais isolado possível de frameworks e tecnologias externas.

Esse modelo permite que você troque, por exemplo, o mecanismo de persistência ou até o framework web sem impactar a maior parte da lógica da aplicação.