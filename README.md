# RunwayTest – Automated Web Testing Framework

## Opis

Projekt predstavlja izradu okvira (frameworka) za automatsko testiranje web aplikacija korištenjem Java jezika, Selenium WebDriver alata i TestNG okvira.

Framework demonstrira primjenu metoda i tehnika testiranja kroz implementaciju automatiziranih UI testnih slučajeva.

---

## Korištene tehnologije

- Java (JDK 17+)
- Maven
- Selenium WebDriver
- TestNG
- WebDriverManager
- Chrome

---

## Arhitektura

Projekt je organiziran prema principu **Page Object Model (POM)** uz korištenje:

- BaseTest klase za upravljanje WebDriverom
- eksplicitnih čekanja (WebDriverWait)
- cross-browser podrške
- automatiziranog izvještavanja (Maven Surefire)

---

## Testirani sustavi

1. **Zara HR** – smoke testovi:
    - Učitavanje početne stranice (zaraHomeLoads)
    - Učitavanje kategorije "Žene" (zaraWomenPageLoads)

2. **SauceDemo** – funkcionalni testovi:
    - Uspješna prijava (loginSuccess)
    - Neuspješna prijava (loginFailureShowsError)
    - Dodavanje proizvoda u košaricu (addItemToCartShowsBadge)

---

## Pokretanje testova
mvn clean test
