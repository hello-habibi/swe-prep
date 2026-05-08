def kelvin_to_fahrenheit(temperature):
    try:
        assert (temperature >= 0), "Colder than absolute zero!"
        return ((temperature - 273) * 1.8) + 32
    except AssertionError:
        print("Assertion error!")


print(kelvin_to_fahrenheit(273))
print(int(kelvin_to_fahrenheit(505.78)))
print(kelvin_to_fahrenheit(-5))
