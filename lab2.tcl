
set ns [new Simulator]

set tf [open p2.tr w]
$ns trace-all $tf

set nf [open p2.nam w]
$ns namtrace-all $nf

# Create nodes
for {set i 0} {$i < 7} {incr i} {
    set n($i) [$ns node]
}

$n(0) label "Ping0"
$n(4) label "Ping4"
$n(5) label "Ping5"
$n(6) label "Ping6"
$n(2) label "Router"

# Create links
$ns duplex-link $n(0) $n(2) 100Mb 300ms DropTail
$ns duplex-link $n(2) $n(6) 1Mb 300ms DropTail
$ns duplex-link $n(5) $n(2) 100Mb 300ms DropTail
$ns duplex-link $n(2) $n(4) 1Mb 300ms DropTail
$ns duplex-link $n(3) $n(2) 1Mb 300ms DropTail
$ns duplex-link $n(1) $n(2) 1Mb 300ms DropTail

# Set queue limits
$ns queue-limit $n(0) $n(2) 5
$ns queue-limit $n(2) $n(6) 2
$ns queue-limit $n(2) $n(4) 3
$ns queue-limit $n(5) $n(2) 5

# Create ping agents
set p0 [new Agent/Ping]
set p4 [new Agent/Ping]
set p5 [new Agent/Ping]
set p6 [new Agent/Ping]

$ns attach-agent $n(0) $p0
$ns attach-agent $n(4) $p4
$ns attach-agent $n(5) $p5
$ns attach-agent $n(6) $p6

$p0 set packetSize_ 50000
$p0 set interval_ 0.0001
$p5 set packetSize_ 60000
$p5 set interval_ 0.00001

$ns connect $p0 $p4
$ns connect $p5 $p6

# Display received packets
Agent/Ping instproc recv {from rtt} {
    $self instvar node_
    puts "Node [$node_ id] received reply from $from, RTT: $rtt"
}

# Link failure and recovery
$ns rtmodel-at 0.9 down $n(2) $n(6)
$ns rtmodel-at 1.5 up $n(2) $n(6)

# Send ping packets
for {set i 1} {$i <= 18} {incr i} {
    set t [expr $i / 10.0]
    $ns at $t "$p0 send"
    $ns at $t "$p5 send"
}

# Finish simulation
proc finish {} {
    global ns nf tf
    $ns flush-trace
    close $tf
    close $nf
    exec nam p2.nam &
    exit 0
}

$ns at 5.0 "finish"
$ns run
