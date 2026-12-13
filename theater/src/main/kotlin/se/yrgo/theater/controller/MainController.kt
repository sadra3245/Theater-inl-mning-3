package se.yrgo.theater.controller

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import se.yrgo.theater.data.SeatRepository
import se.yrgo.theater.domain.Seat
import se.yrgo.theater.services.BookingService
import se.yrgo.theater.services.TheaterService

@Controller
class MainController(private val theaterService: TheaterService, private val bookingService: BookingService,private val seatRepository: SeatRepository) {


    @GetMapping("/helloworld")
    fun showWorld(): String {
        return "helloworld"

    }

    @GetMapping("")
    fun homePage(model : Model): String {
        model.addAttribute("bean", CheckAvailabilityBackingBean())
        model.addAttribute("seats",theaterService.seats)
        return "seatBooking"
    }

    @PostMapping("/checkAvailability")
    fun checkAvailability(@ModelAttribute ("bean") bean: CheckAvailabilityBackingBean,model: Model): String {

    val selectedSeat = theaterService.find(bean.selectedSeatNum,bean.selectedSeatRow)

        bean.result = if (selectedSeat == null) {
            "Seat not found"
        } else {
            val available = bookingService.isSeatFree(selectedSeat)
            "Seat $selectedSeat is ${
                if (available) "available" else "booked"}"
        }
        model.addAttribute("bean", bean)
        model.addAttribute("seats",theaterService.seats)
        return "seatBooking"
    }

    @GetMapping("/bootstrap")
fun createInitialData(model: Model): String {

        val seats : List<Seat> =  theaterService.seats
        seatRepository.saveAll(seats)
        homePage(model)
        model.addAttribute("seats",seats)
    return homePage(model)

}


}