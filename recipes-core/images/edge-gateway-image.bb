SUMMARY = "Edge Gateway image"
DESCRIPTION = "Minimal systemd-based image for the edge gateway project."
LICENSE = "MIT"

inherit core-image

IMAGE_INSTALL = " \
    packagegroup-core-boot \
    ${CORE_IMAGE_EXTRA_INSTALL} \
    os-release \
    hello-gateway \
    ethernet-packet-sniffer \
    capd \
"

IMAGE_FEATURES += "ssh-server-dropbear"

IMAGE_LINGUAS = " "
