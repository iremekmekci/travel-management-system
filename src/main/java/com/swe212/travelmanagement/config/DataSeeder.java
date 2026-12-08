package com.swe212.travelmanagement.config;

import com.swe212.travelmanagement.entity.*;
import com.swe212.travelmanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PassengerRepository passengerRepository;
    private final BusRepository busRepository;
    private final TravelRepository travelRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.admin-password:}")
    private String adminPassword;

    @Value("${app.seed.user-password:}")
    private String userPassword;

    @Override
    public void run(String... args) {
        if (roleRepository.count() > 0) return;

        Role adminRole = new Role(null, "ADMIN");
        Role userRole = new Role(null, "USER");
        roleRepository.save(adminRole);
        roleRepository.save(userRole);

        if (adminPassword != null && !adminPassword.isBlank()) {
            User admin = new User(null, "admin", passwordEncoder.encode(adminPassword), Set.of(adminRole));
            userRepository.save(admin);
        }
        if (userPassword != null && !userPassword.isBlank()) {
            User user = new User(null, "user", passwordEncoder.encode(userPassword), Set.of(userRole));
            userRepository.save(user);
        }

        Passenger p1 = new Passenger(null, "Ali Yilmaz", "Istanbul Kadikoy", "5551112233", null);
        Passenger p2 = new Passenger(null, "Ayse Kaya", "Ankara Cankaya", "5552223344", null);
        Passenger p3 = new Passenger(null, "Mehmet Demir", "Izmir Konak", "5553334455", null);
        passengerRepository.save(p1);
        passengerRepository.save(p2);
        passengerRepository.save(p3);

        Bus b1 = new Bus(null, "Metro", "Istanbul", "Ankara");
        Bus b2 = new Bus(null, "Pamukkale", "Izmir", "Bursa");
        Bus b3 = new Bus(null, "KamilKoc", "Antalya", "Konya");
        busRepository.save(b1);
        busRepository.save(b2);
        busRepository.save(b3);

        Travel t1 = new Travel(null, p1, b1,
                LocalDate.now().plusDays(2), LocalTime.of(8, 30),
                new BigDecimal("350.00"), 12);
        Travel t2 = new Travel(null, p2, b2,
                LocalDate.now().plusDays(4), LocalTime.of(14, 0),
                new BigDecimal("250.00"), 7);
        Travel t3 = new Travel(null, p3, b3,
                LocalDate.now().plusDays(6), LocalTime.of(22, 45),
                new BigDecimal("450.00"), 28);
        travelRepository.save(t1);
        travelRepository.save(t2);
        travelRepository.save(t3);
    }
}
