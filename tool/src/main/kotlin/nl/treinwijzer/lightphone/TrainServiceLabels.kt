package nl.treinwijzer.lightphone

internal val TripLeg.displayServiceLabel: String
    get() = trainServiceLabel(lineLabel, trainType)

internal val Departure.displayServiceLabel: String
    get() = trainServiceLabel(lineLabel, trainType)

private fun trainServiceLabel(lineLabel: String?, trainType: String): String =
    lineLabel?.trim()?.takeIf(String::isNotEmpty) ?: trainType.trim()
