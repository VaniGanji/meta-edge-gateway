PREFIX ?= /usr
BINDIR ?= $(PREFIX)/bin

TARGET = hello-gateway

all: $(TARGET)

$(TARGET): hello-gateway.c
	$(CC) $(CFLAGS) $(LDFLAGS) -o $@ $<

install: $(TARGET)
	install -d $(DESTDIR)$(BINDIR)
	install -m 0755 $(TARGET) $(DESTDIR)$(BINDIR)/

clean:
	rm -f $(TARGET)
