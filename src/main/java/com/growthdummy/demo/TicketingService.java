package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TicketingService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Ticketing> items = new ArrayList<>();
    private long seq = 0;

    public List<Ticketing> findAll() {
        return items;
    }

    public Ticketing create(String name) {
        Ticketing item = new Ticketing(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Ticketing item) {
        System.out.println("created ticketing " + item.getId());
    }
}
