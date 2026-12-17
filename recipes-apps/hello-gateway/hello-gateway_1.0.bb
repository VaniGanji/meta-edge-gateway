SUMMARY = "Hello world application for Edge Gateway Linux"
DESCRIPTION = "Simple C program built from local sources to learn recipe basics."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://hello-gateway.c;subdir=${BP} \
    file://Makefile;subdir=${BP} \
"

EXTRA_OEMAKE = "PREFIX=${prefix} BINDIR=${bindir}"

do_compile() {
    oe_runmake
}

do_install() {
    oe_runmake install DESTDIR=${D}
}
