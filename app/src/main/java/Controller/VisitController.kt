package Controller

import android.content.Context
import Data.IVisitDataManager
import Data.MemoryVisitDataManager
import Entity.Visit
import cr.ac.utn.practicaltest.R

class VisitController {

    private var dataManager: IVisitDataManager = MemoryVisitDataManager
    private var context: Context

    constructor(context: Context){
        this.context = context
    }

    fun addVisit(visit: Visit){
        try {
            dataManager.add(visit)
        } catch (e: Exception){
            throw Exception(context.getString(R.string.ErrorMsgAdd))
        }
    }

    fun updateVisit(visit: Visit){
        try {
            dataManager.update(visit)
        } catch (e: Exception){
            throw Exception(context.getString(R.string.ErrorMsgUpdate))
        }
    }

    fun getVisitById(id: String): Visit?{
        try {
            return dataManager.getById(id)
        } catch (e: Exception){
            throw Exception(context.getString(R.string.ErrorMsgGetById))
        }
    }

    fun removeVisit(id: String){
        try {
            val result = dataManager.getById(id)
            if (result == null){
                throw Exception(context.getString(R.string.MsgDataNoFound))
            }
            dataManager.remove(id)
        } catch (e: Exception){
            throw Exception(context.getString(R.string.ErrorMsgRemove))
        }
    }

    fun getAllVisits(): List<Visit> {
        return dataManager.getAll()
    }
}
