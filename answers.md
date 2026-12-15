Förklara syftet med MainController i applikationen. Beskriv hur controllern samverkar med: 
Modellen (Model).



Modellen (Model).

Modelens syfte är att ta emot data och skicka vidare till frontend. data som till exemepel våran entities.

Vyn (Thymeleaf).

thymeleaf är vad som våran frontend går ut på. vi har våran resursers dvs html sidor och tack vare maincontroller som är en @controller klass som hanterar requests och som returnerar html vyer. 


TheaterService och BookingService

Controller klassen måste ju hämta all data från backend. vilket den gör genom Theaterservice och Bookingservice. som använder sig av repository för att hämta eller skapa/uppdatera data. 



Förklara också vad som händer när användaren skickar formuläret för att kontrollera en plats.

när användaren skickar in seatRow och Num så använder den "POST" med @postmapping då så skickar vi in det till våran metod i controller och med @modelattribute så kan vi lägga det i en Seat objekt och inte behöva skapa en rätt ut från början. köra våra metoder och kolla om det funkar eller ej. skicka tillbaka samma data med svar om ens tillgänglihet.

Vilka fördelar kan Kotlin erbjuda jämfört med Java när man utvecklar en Spring Boot-applikation?  Beskriv minst tre fördelar och ge exempel på hur de kan användas i projektet.

en fördel jag märkte var att det blir svårara att få null exceptions för kotlin tvingar användare att välja där och då. så exempel id : Long? = null. så ifall något går fel, får vi inte en krasch. 
koncis som det heter gör att i kan skriva mindre kod för samma uppgift. 
val och var minskar risken för buggar samt man tydliggör vad som ska ändras i variablerna. 

Förbättra find()-funktionen

vi bytte constructor till en init{} som faktiskt skapar alla våran metoder vi början av objektet. 
förfinade getDescription() utskrivningar.
om vi inte hittar något då kunde det krascha 
med find metoden så kan man alltid sätta Seat? så den kan hantera null åt oss
därför blir seatRow får också "?" så att desss också hantera det.





Förklara rollen av Seat-entiteten och SeatRepository i applikationen. Hur interagerar de med Hibernate?
Beskriv hur de samverkar med Hibernate och databasen.

Seat är våran JPA  entity som vi använder för att mappa då kolumner i  våran table. men med detta behöver vi ha en repository ett sätt att hämta data från våran hibernate. repos hjälper med sökning medan hibernate översätter detta till SQL command som då tar över och skickar till oss respektive data.  



Hur fungerar nullsäkerhet i Kotlin? Förklara särskilt:
Skillnaden mellan en nullable och en non-nullable variabel.

det börjar vi deklarationen där man säger kanske  String och String? 
vid String  = "namn" så säger man tydligt att detta bör aldrig vara en Null.


Varför ett databasgenererat ID kan behöva vara nullable i en JPA-entitet.

för att databasen inte hinner med alltid och därmed bör man tillåta en null. så det skapas som en null. jpa hibernate hinner med och adderar en ID för detta. 

Hur man kan hantera ett värde som eventuellt är null.

man kan tillkalla det med en safe call. där vi anropar data som vi vet ej blir null eller inte. vi säger att variabel namn tillkallar vi och vill har length för den. då säger vi name?.length. om det finns ett riktigt namn får vi längen om inte får vi "null" annars kan man göra if satser med, med olika scenarios. 

Skapa initial data
Vad gör funktionen createInitialData() i MainController?
Beskriv steg för steg:

Varifrån kommer informationen om platserna?

den tar emot det genom en objekt av list<Seats> som vi hämtar genom servicen. som vi tar emot och sparar


Vad gör seatRepository.saveAll()?

den tar emot en lista av seat och ber repon att persista alla entities (Seats)

Hur sparas informationen i databasen?

genom repot som pratar med jpa dvs entitymanager och hibernate som persistar all data vilket är seats i detta fallet. 

Vad händer när funktionen anropar homePage(model)?

den tillkallar sidan homepage och stoppar in model som har seats i den. 
på frontend tillkopplar vi det med attributenamnet "seats"

Skriv ett exempel på en metod i SeatRepository som hämtar alla platser i en viss rad, till exempel rad A.

 fun findAllSeatsBySeatRow(seatRow: Char): List<Seat>
 så skrivar man bara in det genom service med seatRepository.findAllSeatsBySeatRow('A')

Förklara också hur Spring Data JPA vet vilken fråga som ska köras utifrån metodens namn.
detta är vad repo är bra på. den hjälper oss översätta från våran språk till sql queries. 


 Vanlig klass eller data class?

 data classen är gjort för att enbart skapa och bära data. så den skapar direkt i konstrutkorn till skillnad från class som vi använde. där vi ska tillkalla init {} för att få samma funktion. 

I JPA-övningen använder vi en vanlig Kotlin-klass för Seat i stället för en data class.
Förklara varför en vanlig klass ofta är ett bättre val för JPA-entiteter.

det är just den frihetenv vi får med en normal class där vi kan använder oss av equals samt hashcode för att försäkra sig med att den funka för jpa. (entities)


Nämn minst två egenskaper hos Kotlin data class som kan skapa problem när klassen används som en JPA-entitet.

den genererar equals och hashcode men problemet vi såg med @id är att den bör vara av typen Long? '?' vilket blir svårt med data klass som bara genererar samt klass använder sig inte nödvändigtviss av final om du inte säger det. men i klass säger vi då val eller var. 

I Seat-entiteten används @Id och @GeneratedValue.

Förklara:
Vad dessa annoteringar gör.

Id mappas som en PK i våran sql table. och generatedValue så säger vi till den hur den ska utföra en automation av generation. så identity eller auto som kan bero på vilken databas man använder. mysql eller sql.

När ID:t får sitt värde.
Varför ID-fältet kan deklareras som Long? och få startvärdet null.

för det jag skrev innan om att när vi skapar ett objekt av Seat så skapas det i våran JVM minne och därmed behövs det en insert. under den tiden så har vi en Long id som är null tyvärr och då kraschar det. men i java så får det vara null innan vi sätter in data på id:et. det är största skillnaden med java och kotlin. där vi är tvugna även med id. 
