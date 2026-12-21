SUMMARY = "Multithreaded Ethernet packet sniffer using libpcap"
DESCRIPTION = "Captures Ethernet frames with libpcap and parses Ethernet, \
802.1Q VLAN, IPv4, TCP and UDP headers in a producer-consumer pipeline."
HOMEPAGE = "https://github.com/VaniGanji/ethernet-packet-sniffer"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=e0f07cc02cc69e573277cab2c9469652"

SRC_URI = "git://github.com/VaniGanji/ethernet-packet-sniffer.git;protocol=https;branch=main"
SRCREV = "d155268eb46f3c1514cd3d27d0ed2150c5f1303d"

PV = "1.0+git"

S = "${WORKDIR}/git"

DEPENDS = "libpcap"

EXTRA_OEMAKE = "PREFIX=${prefix} BINDIR=${bindir}"

do_compile() {
    oe_runmake -C ${S}/C
}

do_install() {
    oe_runmake -C ${S}/C install DESTDIR=${D}
}
