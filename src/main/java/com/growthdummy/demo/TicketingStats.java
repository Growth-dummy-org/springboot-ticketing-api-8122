package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 5). */
public final class TicketingStats {

    private TicketingStats() {
    }

    public static int count(List<Ticketing> items) {
        return items == null ? 0 : items.size();
    }
}
