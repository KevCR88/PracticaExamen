package Data

import Entity.Visit

interface IVisitDataManager {
    fun add(visit: Visit)
    fun update(visit: Visit)
    fun remove(id: String)
    fun getAll(): List<Visit>
    fun getById(id: String): Visit?
}
