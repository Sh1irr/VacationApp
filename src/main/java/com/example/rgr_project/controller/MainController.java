package com.example.rgr_project.controller;

import com.example.rgr_project.entity.Country;
import com.example.rgr_project.entity.Hotel;
import com.example.rgr_project.entity.Resort;
import com.example.rgr_project.service.CountryService;
import com.example.rgr_project.service.HotelService;
import com.example.rgr_project.service.ResortService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final CountryService countryService;
    private final ResortService resortService;
    private final HotelService hotelService;

    @GetMapping("/")
    public String home(Model model, Authentication authentication) {
        model.addAttribute("username", authentication.getName());
        model.addAttribute("roles", authentication.getAuthorities().toString());
        model.addAttribute("countries", countryService.getAllCountries());

        return "index";
    }

    // КРАЇНИ
    @PostMapping("/country/add")
    public String addCountry(Country country) {
        countryService.saveCountry(country);
        return "redirect:/";
    }

    @PostMapping("/country/delete/{id}")
    public String deleteCountry(@PathVariable Long id) {
        countryService.deleteCountry(id);
        return "redirect:/";
    }

    //КУРОРТИ
    @GetMapping("/country/{id}/resorts")
    public String viewResorts(@PathVariable Long id, Model model, Authentication authentication) {
        model.addAttribute("username", authentication.getName());
        String roles = authentication.getAuthorities().stream()
                .map(a -> a.getAuthority().replace("ROLE_", ""))
                .collect(Collectors.joining(", "));
        model.addAttribute("roles", "[" + roles + "]");
        Country country = countryService.getCountryById(id);
        model.addAttribute("country", country);
        model.addAttribute("resorts", resortService.getResortsByCountryId(id));

        return "resorts";
    }

    @PostMapping("/resort/add")
    public String addResort(@RequestParam Long countryId, @RequestParam String name, @RequestParam String description) {
        Country country = countryService.getCountryById(countryId);

        Resort resort = new Resort();
        resort.setName(name);
        resort.setDescription(description);
        resort.setCountry(country);

        resortService.saveResort(resort);

        return "redirect:/country/" + countryId + "/resorts";
    }

    @PostMapping("/resort/delete/{id}")
    public String deleteResort(@PathVariable Long id) {
        // Треба дізнатися ID країни перед видаленням, щоб правильно повернутися назад
        Resort resort = resortService.getResortById(id);
        Long countryId = resort.getCountry().getId();

        resortService.deleteResort(id);

        return "redirect:/country/" + countryId + "/resorts";
    }

    //ГОТЕЛІ
    @GetMapping("/resort/{id}/hotels")
    public String viewHotels(@PathVariable Long id, Model model, Authentication authentication) {
        model.addAttribute("username", authentication.getName());
        String roles = authentication.getAuthorities().stream()
                .map(a -> a.getAuthority().replace("ROLE_", ""))
                .collect(Collectors.joining(", "));
        model.addAttribute("roles", "[" + roles + "]");

        Resort resort = resortService.getResortById(id);
        model.addAttribute("resort", resort);
        model.addAttribute("hotels", hotelService.getHotelsByResortId(id));

        return "hotels";
    }

    @PostMapping("/hotel/add")
    public String addHotel(@RequestParam Long resortId,
                           @RequestParam String name,
                           @RequestParam Integer stars) {
        Resort resort = resortService.getResortById(resortId);

        Hotel hotel = new Hotel();
        hotel.setName(name);
        hotel.setStars(stars);
        hotel.setResort(resort);
        hotelService.saveHotel(hotel);

        return "redirect:/resort/" + resortId + "/hotels";
    }

    @PostMapping("/hotel/delete/{id}")
    public String deleteHotel(@PathVariable Long id) {
        Hotel hotel = hotelService.getHotelById(id);
        Long resortId = hotel.getResort().getId();

        hotelService.deleteHotel(id);

        return "redirect:/resort/" + resortId + "/hotels";
    }
}
