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