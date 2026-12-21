SUMMARY = "capd - Linux packet capture daemon in Rust"
DESCRIPTION = "Raw AF_PACKET capture daemon with an epoll event loop, FIFO and \
Unix domain socket control channels and systemd notify/watchdog support."
HOMEPAGE = "https://github.com/VaniGanji/ethernet-packet-sniffer"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=e0f07cc02cc69e573277cab2c9469652"

SRC_URI = "git://github.com/VaniGanji/ethernet-packet-sniffer.git;protocol=https;branch=main"
SRCREV = "98ed0e60c4aa7ffe273e3c000d734bc788e8b65a"

PV = "0.1.0+git"

S = "${WORKDIR}/git"

# The Cargo project lives in the Rust/ subfolder of the repository
CARGO_SRC_DIR = "Rust"

inherit cargo cargo-update-recipe-crates
require ${BPN}-crates.inc
