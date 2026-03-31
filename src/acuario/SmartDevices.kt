package acuario

open class SmartDevice(
    val name: String,
    val category: String,
    val deviceType: String
) {
    fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}

class SmartTvDevice(
    name: String,
    category: String,
    deviceType: String,
    var volume: Int = 10,
    var channel: Int = 1
) : SmartDevice(name, category, deviceType) {

    fun decreaseVolume() {
        if (volume > 0) volume--
    }

    fun previousChannel() {
        if (channel > 1) channel--
    }

    fun printSmartTvInfo() {
        printDeviceInfo()
        println("Volume: $volume, Channel: $channel")
    }
}

class SmartLightDevice(
    name: String,
    category: String,
    deviceType: String,
    var brightness: Int = 100
) : SmartDevice(name, category, deviceType) {

    fun decreaseBrightness() {
        if (brightness > 0) brightness -= 10
        if (brightness < 0) brightness = 0
    }

    fun printSmartLightInfo() {
        printDeviceInfo()
        println("Brightness: $brightness")
    }
}

class SmartHome(
    val tvDevice: SmartTvDevice,
    val lightDevice: SmartLightDevice,
    var deviceStatus: String = "off",
    var deviceTurnOnCount: Int = 0
) {

    fun decreaseTvVolume() {
        if (deviceStatus == "on") {
            tvDevice.decreaseVolume()
            println("TV Volume decreased")
        } else {
            println("Device is off")
        }
    }

    fun changeTvChannelToPrevious() {
        if (deviceStatus == "on") {
            tvDevice.previousChannel()
            println("TV Channel changed to previous")
        } else {
            println("Device is off")
        }
    }

    fun printSmartTvInfo() {
        if (deviceStatus == "on") {
            tvDevice.printSmartTvInfo()
        } else {
            println("Device is off")
        }
    }

    fun printSmartLightInfo() {
        if (deviceStatus == "on") {
            lightDevice.printSmartLightInfo()
        } else {
            println("Device is off")
        }
    }

    fun decreaseLightBrightness() {
        if (deviceStatus == "on") {
            lightDevice.decreaseBrightness()
            println("Light brightness decreased")
        } else {
            println("Device is off")
        }
    }

    fun turnOnDevice() {
        if (deviceStatus != "on") {
            deviceStatus = "on"
            deviceTurnOnCount++
            println("Device turned on")
        } else {
            println("Device already on")
        }
    }
}