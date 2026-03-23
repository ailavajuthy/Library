package com.aditi.library.controller;
import com.aditi.library.model.CheckedOut;
import com.aditi.library.service.CheckedOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/checkouts")
@CrossOrigin(origins = "*")
public class CheckedOutController {
    @Autowired
    private CheckedOutService checkedOutService;

    @GetMapping
    public List<CheckedOut> getAllCheckouts(){
        return checkedOutService.getAllCheckouts();
    }
    @GetMapping("/user/{userId}")
    public List<CheckedOut> getUserCheckouts(@PathVariable Integer userId){
        return checkedOutService.getCheckoutsByUser(userId);
    }

    @PostMapping("/checkout")
    public String checkoutBook(@RequestParam Integer userId, @RequestParam Integer bookId){
        return checkedOutService.checkoutBook(userId, bookId);
    }

    @PutMapping("/return/{checkoutId}")
    public String returnBook(@PathVariable Integer checkoutId) {
        return checkedOutService.returnBook(checkoutId);
    }
}
