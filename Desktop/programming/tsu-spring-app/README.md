# TSU Spring Boot Project

ეს არის სასწავლო პროექტი, რომელიც აკმაყოფილებს შემდეგ მოთხოვნებს:

## 1. Project Structure & Templates
- **1.1 Structure:** Maven-ის სწორი სტრუქტურა.
- **1.2 Static Resources:** `style.css` და `logo.png` (/static/ ფოლდერში).
- **1.3 Thymeleaf:** HTML გვერდების რენდერისთვის.

## 2. Logging
- **2.1 Level:** `logging.level.ge.tsu=DEBUG` (application.properties).
- **2.2 Console:** კონფიგურირებულია ნაგულისხმევად.
- **2.3 File:** `logs/app.log` (application.properties).
- **2.4 Code:** `SLF4J` გამოყენებულია `info`, `warn` და `error` დონეებზე სერვისებში და კონტროლერებში.

## 3. Interactive Web Application
- **3.1 Form:** პროდუქტის დამატების ფორმა POST მეთოდით.
- **3.2 File Upload:** პროდუქტის სურათის ატვირთვა.
- **3.3 Validation:** `@NotBlank`, `@Min`, `@NotNull` ანოტაციები მოდელზე.
- **3.4 Errors:** შეცდომების გამოტანა ტემპლეიტში.
- **3.5 PRG Pattern:** `redirect:/products` წარმატებული შენახვის შემდეგ.

## 4. Working with Databases
- **4.1 DB:** H2 (In-memory).
- **4.2 Entities:** `Category` და `Product`.
- **4.3 Repository:** `JpaRepository` ინტერფეისები.
- **4.4 Service:** `CategoryService` და `ProductService`.
- **4.5 Relationship:** `@ManyToOne` / `@OneToMany` კავშირი.
- **4.6 CRUD:** სრულად იმპლემენტირებული.

## 5. Configuration & Profiles
- **5.1 Custom Params:** `app.custom.title`, `app.custom.footer`.
- **5.2 @ConfigurationProperties:** `AppConfig` კლასი.
- **5.3 Profile:** `dev` და `prod` პროფილები.
- **5.4 Profile Files:** `application-dev.properties` და `application-prod.properties`.

## 6. REST Web Services
- **6.1 RestController:** `ProductRestController`.
- **6.2 HTTP Methods:** `GET` და `DELETE`.
- **6.3 JSON Response:** `ProductDTO` გამოყენებულია პასუხისთვის.

### როგორ გავუშვათ:
1. გამოიყენეთ `mvn spring-boot:run`
2. გადადით `http://localhost:8080/products`
3. H2 კონსოლი: `http://localhost:8080/h2-console`
