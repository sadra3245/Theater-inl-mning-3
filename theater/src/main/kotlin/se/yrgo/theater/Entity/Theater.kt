package se.yrgo.theater.Entity

import se.yrgo.theater.domain.Seat
import java.math.BigDecimal




class Theater {

    private val hiddenSeats = mutableListOf<Seat>()

    constructor() {

        fun getPrice(row: Int, num: Int) : BigDecimal {
            return when {
                row >=14 -> BigDecimal(14.50)
                num <=3 || num >= 34 -> BigDecimal(16.50)
                row == 1 -> BigDecimal(21)
                else -> BigDecimal(18)
            }

        }

        fun getDescription(row: Int, num: Int) : String {
            return when {
                row == 15 -> "Back Row"
                row == 14 -> "Cheaper se.yrgo.theater.Entity.Seat"
                num <=3 || num >= 34 -> "Restricted View"
                row <=2 -> "Best View"
                else -> "Standard se.yrgo.theater.Entity.Seat"
            }
        }

        for (row in 1..15) {
            for (num in 1..36) {
                hiddenSeats.add(Seat(seatRow =  row.toChar(), num =  num, price =  getPrice(row,num), description =  getDescription(row,num) ))
            }
        }

    }

	val seats
    get() = hiddenSeats.toList()

}
