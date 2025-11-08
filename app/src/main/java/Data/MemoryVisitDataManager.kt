package Data

import Entity.Visit

object MemoryVisitDataManager : IVisitDataManager {

    private var visitList = mutableListOf<Visit>()

    override fun add(visit: Visit) {
        visitList.add(visit)
    }

    override fun update(visit: Visit) {
        remove(visit.ID)
        add(visit)
    }

    override fun remove(id: String) {
        visitList.removeIf { it.ID.trim() == id.trim() }
    }

    override fun getAll(): List<Visit> = visitList

    override fun getById(id: String): Visit? {
        val result = visitList.filter { it.ID.trim() == id.trim() }
        return if (result.any()) result[0] else null
    }
}
