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

inherit cargo cargo-update-recipe-crates systemd useradd
# --- systemd service ---
SYSTEMD_SERVICE:${PN} = "capd.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

# --- dedicated system user, no login, no home directory ---
USERADD_PACKAGES = "${PN}"
USERADD_PARAM:${PN} = "--system --no-create-home --home-dir /nonexistent \
                       --shell /bin/false --user-group capd"

do_install:append() {
    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${S}/Rust/systemd/capd.service ${D}${systemd_system_unitdir}/capd.service

    # Adapt the desktop unit file to this image
    sed -i -e 's#/usr/local/bin/capd#${bindir}/capd#' \
           -e 's#^User=.*#User=capd#' \
           ${D}${systemd_system_unitdir}/capd.service
}
CARGO_BUILD_FLAGS:append = " --bin capd"
require ${BPN}-crates.inc
