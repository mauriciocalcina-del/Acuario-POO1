package acuario

fun probarSmartDevices() {
    val tv = SmartTvDevice("Samsung TV", "Entertainment", "TV")
    val light = SmartLightDevice("Philips Hue", "Lighting", "Light")

    val smartHome = SmartHome(tv, light)

    // Intentamos hacer acciones con el dispositivo apagado
    smartHome.decreaseTvVolume()        // debe decir "Device is off"
    smartHome.printSmartTvInfo()        // debe decir "Device is off"

    // Encendemos dispositivo
    smartHome.turnOnDevice()            // "Device turned on"

    // Ahora sí podemos usar métodos
    smartHome.printSmartTvInfo()        // muestra info
    smartHome.decreaseTvVolume()        // baja volumen
    smartHome.changeTvChannelToPrevious() // cambia canal
    smartHome.printSmartTvInfo()        // muestra cambios

    smartHome.printSmartLightInfo()     // muestra brillo
    smartHome.decreaseLightBrightness() // disminuye brillo
    smartHome.printSmartLightInfo()     // muestra cambios

    println("Device turned on count: ${smartHome.deviceTurnOnCount}")
}

fun main() {
    probarSmartDevices()
}