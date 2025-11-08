package Entity

import java.time.LocalDate

class Visit {

    private var id: String = ""
    private var residentId: String = ""
    private var visitorName: String = ""
    private var visitDate: LocalDate? = null
    private var visitHour: String = ""
    private var reason: String = ""

    constructor()

    constructor(
        id: String,
        residentId: String,
        visitorName: String,
        visitDate: LocalDate,
        visitHour: String,
        reason: String
    ) {
        this.id = id
        this.residentId = residentId
        this.visitorName = visitorName
        this.visitDate = visitDate
        this.visitHour = visitHour
        this.reason = reason
    }

    var ID: String
        get() = this.id
        set(value) { this.id = value }

    var ResidentID: String
        get() = this.residentId
        set(value) { this.residentId = value }

    var VisitorName: String
        get() = this.visitorName
        set(value) { this.visitorName = value }

    var VisitDate: LocalDate?
        get() = this.visitDate
        set(value) { this.visitDate = value }

    var VisitHour: String
        get() = this.visitHour
        set(value) { this.visitHour = value }

    var Reason: String
        get() = this.reason
        set(value) { this.reason = value }

    fun Summary(): String {
        return "Visita de $visitorName a residente $residentId el día $visitDate a las $visitHour"
    }
}
