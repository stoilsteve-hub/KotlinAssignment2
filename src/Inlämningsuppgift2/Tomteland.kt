package assignment2


/*
Tomtarna på Nordpolen har en strikt chefs-hierarki
Högsta chefen för allt är "Tomten"
Under "Tomten" jobbar "Glader" och "Butter"
Under "Glader" jobbar "Tröger", "Trötter"och "Blyger"
Under "Butter" jobbar "Rådjuret", "Nyckelpigan", "Haren" och "Räven"
Under "Trötter" jobbar "Skumtomten"
Under "Skumtomten" jobbar "Dammråttan"
Under "Räven" jobbar "Gråsuggan" och "Myran"
Under "Myran" jobbar "Bladlusen"

Er uppgift är att illustrera tomtens arbetshierarki i en lämplig datastruktur.
(Det finns flera tänkbara datastrukturer här)

Skriv sedan en funktion där man anger ett namn på tomten eller någon av hens underhuggare som
inparameter.
Funktionen listar sedan namnen på alla underlydandesom en given person har
Expempel: Du anger "Trötter" och får som svar ["Skumtomten", "Dammråttan"]"

För att bli godkänd på uppgiften måste du använda rekursion.

 */

class Tomteland {

    // I chose a Map to store the hierarchy because it lets me look up any elf by name quickly.
    // Each entry maps a boss to a list of the people who work directly under them.
    // I only store direct relationships - so Räven maps to [Gråsuggan, Myran], not to Bladlusen,
    // because Bladlusen works under Myran, not under Räven directly.
    // Elves with nobody below them (like Tröger) just aren't in the map at all.
    private val hierarchy: Map<String, List<String>> = mapOf(
        "Tomten" to listOf("Glader", "Butter"),
        "Glader" to listOf("Tröger", "Trötter", "Blyger"),
        "Butter" to listOf("Rådjuret", "Nyckelpigan", "Haren", "Räven"),
        "Trötter" to listOf("Skumtomten"),
        "Skumtomten" to listOf("Dammråttan"),
        "Räven" to listOf("Gråsuggan", "Myran"),
        "Myran" to listOf("Bladlusen")
    )

    // This function takes a name and finds everyone who works under that elf, at all levels.
    // It works by looking up who reports directly to currentName, adding each one to the result list,
    // then calling itself again for each of those elves to go one level deeper.
    // When it reaches an elf with nobody below them the loop doesn't run and the recursion stops.
    fun getUnderlings(currentName: String, res: MutableList<String>): List<String> {
        val directUnderlings = hierarchy[currentName] ?: emptyList()
        for (underling in directUnderlings) {
            res.add(underling)            // add this elf to the result
            getUnderlings(underling, res) // then go deeper and find their subordinates too
        }
        return res
    }

}
fun main() {
    val tl = Tomteland()

    // Test case: Trötter
    val underlings = tl.getUnderlings("Trötter", mutableListOf())
    println("Underlings to Trötter: $underlings")

    // Test case: Tomten (The whole hierarchy)
    val allUnderlings = tl.getUnderlings("Tomten", mutableListOf())
    println("Everyone under Tomten: $allUnderlings")
}

