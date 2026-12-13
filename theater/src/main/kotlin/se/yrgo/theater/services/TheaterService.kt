package se.yrgo.theater.services

import org.springframework.stereotype.Service
import se.yrgo.theater.data.SeatRepository
import se.yrgo.theater.domain.Seat
import java.math.BigDecimal

@Service
class TheaterService(private  val seatrep: SeatRepository) {


    private val hiddenSeats = mutableListOf<Seat>()

    init  {

        fun getPrice(row: Int, num: Int) : BigDecimal {
            return when {
                row >=14 -> BigDecimal.valueOf(14.50)
                num <=3 || num >= 34 -> BigDecimal.valueOf(16.50)
                row == 1 -> BigDecimal.valueOf(21)
                else -> BigDecimal.valueOf(18)
            }

        }

        fun getDescription(row: Int, num: Int) : String {
            return when {
                row == 15 -> "Back Row"
                row == 14 -> "Cheaper se.yrgo.theater.Entity.Seat"
                num !in 4..<34 -> "Restricted View"
                row <=2 -> "Best View"
                else -> "Standard se.yrgo.theater.Entity.Seat"
            }
        }

        for (row in 1..15) {
            for (num in 1..36) {
                val rowChar = ('A' + row -1)
                hiddenSeats.add(Seat(seatRow = rowChar, num =  num, price =   getPrice(row,num), description =  getDescription(row,num) ))
            }
        }
    }

    fun find(num: Int, row: Char): Seat {
        return seatrep.findSeatBySeatRowAndNum(row, num)
    }

	val seats
    get() = hiddenSeats.toList()
}