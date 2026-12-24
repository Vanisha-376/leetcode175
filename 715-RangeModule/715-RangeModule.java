// Last updated: 12/24/2026, 9:12:41 AM
1class RangeModule {
2    TreeMap<Integer, Integer> m = new TreeMap<>();
3    public RangeModule() {}
4    
5    public void addRange(int s, int e) { // s: start, e: end
6        // find overlap ranges, calc merged range, clear overlapped ranges, insert merged range
7        var L = m.floorEntry(s); // left possible overlap entry
8        var R = m.floorEntry(e); // right possible overlap entry
9
10        if (L != null && L.getValue() >= s) s = L.getKey(); // update overlap start
11        if (R != null && R.getValue() > e) e = R.getValue(); // update overlap end
12
13        m.subMap(s, e).clear(); // clear all overlapped entries
14        m.put(s, e); // save final merged entry
15    }
16    
17    public boolean queryRange(int s, int e) {
18        var L = m.floorEntry(s);
19        return L != null && L.getValue() >= e; // if there exist a range: start <+ s, end >= e
20    }
21    
22    public void removeRange(int s, int e) {
23        var L = m.floorEntry(s); // left possible overlap entry
24        var R = m.floorEntry(e); // right possible overlap entry
25
26        if (L != null && L.getValue() > s) m.put(L.getKey(), s); // after removal, if anything left
27        if (R != null && R.getValue() > e) m.put(e, R.getValue()); // after removal, if anything left
28
29        m.subMap(s, e).clear(); // removal
30    }
31}
32
33