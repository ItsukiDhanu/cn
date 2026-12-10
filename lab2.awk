
BEGIN {
    count = 0
}

{
    if ($1 == "d")
        count++
}

END {
    print "Total packets dropped due to congestion:", count
}
