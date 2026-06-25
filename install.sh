#!/bin/bash

echo "====================================="
echo " SNST Vietnam "
echo " Installation Script v1.0.0"
echo "====================================="
echo ""

# Kiểm tra quyền root
if [ "$EUID" -ne 0 ]; then
    echo "[ERROR] Please run with sudo:"
    echo "        sudo bash install.sh"
    exit 1
fi

# Bước 1: Cài JDK 8
echo "[1/3] Checking Java..."
if java -version 2>&1 | grep -q "1.8"; then
    echo "      Java 8 already installed. Skipping."
else
    echo "      Installing JDK 8..."
    rpm -ivh jdk-8u202-linux-x64.rpm
    if [ $? -ne 0 ]; then
        echo "[ERROR] JDK installation failed!"
        exit 1
    fi
    echo "      Java 8 installed successfully!"
fi

# Bước 2: Copy file app vào /opt
echo "[2/3] Installing SNST App..."
mkdir -p /opt/snst-app
cp snst-app-1.0.0.jar /opt/snst-app/
if [ $? -ne 0 ]; then
    echo "[ERROR] Failed to copy app file!"
    exit 1
fi
echo "      App installed to /opt/snst-app/"

# Bước 3: Tạo lệnh chạy app
echo "[3/3] Creating launcher..."
cat > /usr/local/bin/snst-app << 'LAUNCHER'
#!/bin/bash
java -jar /opt/snst-app/snst-app-1.0.0.jar
LAUNCHER
chmod +x /usr/local/bin/snst-app

echo ""
echo "====================================="
echo " Installation complete!"
echo ""
echo " To run the app, type:"
echo "   snst-app"
echo ""
echo " Or directly:"
echo "   java -jar /opt/snst-app/snst-app-1.0.0.jar"
echo "====================================="