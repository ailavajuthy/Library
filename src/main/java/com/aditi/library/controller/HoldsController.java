package com.aditi.library.controller;
import com.aditi.library.model.Holds;
import com.aditi.library.service.HoldsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/holds")
@CrossOrigin(origins = "*")
public class HoldsController {
    @Autowired
    private HoldsService holdsService;

    @GetMapping("/user/{userId}")
    public List<Holds> getUserHolds(@PathVariable Integer userId) {
        return holdsService.getActiveHoldsByUser(userId);
    }
    @GetMapping
    public List<Holds> getAllHolds() {
        return holdsService.getAllHolds();
    }

    @PostMapping("/place")
    public String placeHold(@RequestParam Integer userId, @RequestParam Integer bookId) {
        return holdsService.placeHold(userId, bookId);
    }

    @PutMapping("/cancel/{holdId}")
    public String cancelHold(@PathVariable Integer holdId) {
        return holdsService.cancelHold(holdId);
    }
}
