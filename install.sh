#!/bin/bash

echo "====================================="
echo " SNST Vietnam"
echo " Installation Script v1.0.0"
echo "====================================="
echo ""

# Kiểm tra quyền root
if [ "$EUID" -ne 0 ]; then
    echo "[ERROR] Please run with sudo:"
    echo "        sudo bash install.sh"
    exit 1
fi

# Lấy tên user thường đang đăng nhập
REAL_USER=$(who | awk '{print $1}' | head -1)
DESKTOP_DIR="/home/$REAL_USER/Desktop"

# Bước 1: Cài Oracle JDK 8
echo "[1/4] Installing JDK 8..."

if [ -f "/etc/redhat-release" ]; then
    # CentOS / RedHat — || true để bỏ qua lỗi "already installed"
    rpm -Uvh jdk-8u202-linux-x64.rpm 2>/dev/null || true
    ln -sf /usr/java/jdk1.8.0_202-amd64/bin/java /usr/bin/java
    echo 'export PATH=/usr/java/jdk1.8.0_202-amd64/bin:$PATH' >> /etc/profile
    echo 'export PATH=/usr/java/jdk1.8.0_202-amd64/bin:$PATH' >> /etc/bashrc
    source /etc/bashrc
else
    # Ubuntu / Debian
    if [ ! -f "jdk-8u202-linux-x64.tar.gz" ]; then
        echo "[ERROR] Missing file: jdk-8u202-linux-x64.tar.gz"
        exit 1
    fi
    mkdir -p /usr/java
    tar -xzf jdk-8u202-linux-x64.tar.gz -C /usr/java/
    if [ $? -ne 0 ]; then
        echo "[ERROR] JDK installation failed!"
        exit 1
    fi
    ln -sf /usr/java/jdk1.8.0_202/bin/java /usr/bin/java
    echo 'export PATH=/usr/java/jdk1.8.0_202/bin:$PATH' >> /etc/profile
    echo 'export PATH=/usr/java/jdk1.8.0_202/bin:$PATH' >> /etc/bashrc
    source /etc/bashrc
fi
echo "      JDK 8 installed!"

# Bước 2: Copy file app vào /opt
echo "[2/4] Installing SNST App..."
mkdir -p /opt/snst-app
cp snst-app-1.0.1.jar /opt/snst-app/
cp app_icon.png /opt/snst-app/
if [ $? -ne 0 ]; then
    echo "[ERROR] Failed to copy app file!"
    exit 1
fi
echo "      App installed to /opt/snst-app/"

# Bước 3: Tạo lệnh chạy app
echo "[3/4] Creating launcher..."
if [ -f "/etc/redhat-release" ]; then
    cat > /usr/local/bin/snst-app << 'LAUNCHER'
#!/bin/bash
export PATH=/usr/java/jdk1.8.0_202-amd64/bin:$PATH
java -jar /opt/snst-app/snst-app-1.0.1.jar
LAUNCHER
else
    cat > /usr/local/bin/snst-app << 'LAUNCHER'
#!/bin/bash
export PATH=/usr/java/jdk1.8.0_202/bin:$PATH
java -jar /opt/snst-app/snst-app-1.0.1.jar
LAUNCHER
fi
chmod +x /usr/local/bin/snst-app

# Bước 4: Tạo shortcut Desktop
echo "[4/4] Creating desktop shortcut..."
cat > $DESKTOP_DIR/snst-app.desktop << DESKTOP
[Desktop Entry]
Version=1.0
Type=Application
Name=SNST Vietnam
Comment=SNST Vietnam Application
Exec=/usr/local/bin/snst-app
Icon=/opt/snst-app/app_icon.png
Terminal=false
Categories=Application;
DESKTOP

chmod +x $DESKTOP_DIR/snst-app.desktop
chown $REAL_USER:$REAL_USER $DESKTOP_DIR/snst-app.desktop
echo "      Desktop shortcut created!"

echo ""
echo "====================================="
echo " Installation complete!"
echo ""
echo " Double click SNST Vietnam icon on Desktop"
echo " Or type: snst-app"
echo "====================================="