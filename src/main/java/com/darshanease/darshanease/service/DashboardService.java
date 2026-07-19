package com.darshanease.darshanease.service;

import com.darshanease.darshanease.repository.BookingRepository;
import com.darshanease.darshanease.repository.SlotRepository;
import com.darshanease.darshanease.repository.TempleRepository;
import com.darshanease.darshanease.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final UserRepository userRepository;
    private final TempleRepository templeRepository;
    private final SlotRepository slotRepository;
    private final BookingRepository bookingRepository;

    public DashboardService(
            UserRepository userRepository,
            TempleRepository templeRepository,
            SlotRepository slotRepository,
            BookingRepository bookingRepository
    ) {
        this.userRepository = userRepository;
        this.templeRepository = templeRepository;
        this.slotRepository = slotRepository;
        this.bookingRepository = bookingRepository;
    }

    public Map<String, Long> getDashboard() {

        Map<String, Long> dashboard = new HashMap<>();

        dashboard.put("totalUsers", userRepository.count());
        dashboard.put("totalTemples", templeRepository.count());
        dashboard.put("totalSlots", slotRepository.count());
        dashboard.put("totalBookings", bookingRepository.count());

        return dashboard;
    }
}