package com.avaclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CpsTracker {
    private static final List<Long> left = new ArrayList<Long>();
    private static final List<Long> right = new ArrayList<Long>();

    public static void click(int button) {
        long now = System.currentTimeMillis();
        if (button == 0) left.add(now);
        else if (button == 1) right.add(now);
    }

    private static int count(List<Long> list) {
        long cutoff = System.currentTimeMillis() - 1000L;
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() < cutoff) it.remove();
        }
        return list.size();
    }

    public static int left() { return count(left); }
    public static int right() { return count(right); }
}
