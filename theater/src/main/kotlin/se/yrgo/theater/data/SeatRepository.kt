package se.yrgo.theater.data

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import se.yrgo.theater.domain.Seat
@Repository

interface SeatRepository : JpaRepository<Seat, Long> {


    fun findSeatBySeatRowAndNum(seatRow: Char,num :Int): Seat


    fun findAllSeatsBySeatRow(seatRow: Char): List<Seat>

}