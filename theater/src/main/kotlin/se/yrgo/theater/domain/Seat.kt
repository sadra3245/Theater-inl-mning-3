package se.yrgo.theater.domain

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "seats")
class Seat(
    @field:Id
    @field:GeneratedValue (strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val seatRow: Char? = 'A',
    val num: Int? = 0,
    val price: BigDecimal = BigDecimal.ZERO,
    val description: String = ""
)
{
    override fun toString(): String = "se.yrgo.theater.Entity.Seat $seatRow-$num $$price ($description)"
}