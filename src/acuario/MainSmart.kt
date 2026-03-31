package acuario

fun probarSmartDevices() {
    val tv = SmartTvDevice("Samsung TV", "Entertainment", "TV")
    val light = SmartLightDevice("Philips Hue", "Lighting", "Light")

    val smartHome = SmartHome(tv, light)

    // Intentamos hacer acciones con el dispositivo apagado
    smartHome.decreaseTvVolume()
    smartHome.printSmartTvInfo()

    // Encendemos dispositivo
    smartHome.turnOnDevice()

    // Ahora sí podemos usar métodos
    smartHome.printSmartTvInfo()
    smartHome.decreaseTvVolume()
    smartHome.changeTvChannelToPrevious()
    smartHome.printSmartTvInfo()

    smartHome.printSmartLightInfo()
    smartHome.decreaseLightBrightness()
    smartHome.printSmartLightInfo()

    println("Device turned on count: ${smartHome.deviceTurnOnCount}")
}

fun main() {
    probarSmartDevices()
}