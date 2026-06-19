# 🌊 Ocean Voyage Race Simulation

Simulate a **50-day ocean race**! Create 10 steamships, 10 sailboats, and 10 submarines, race them, then print the results.

Write a simulation with many objects. Design the way the states of objects evolve and the way they "communicate" with each other. Use inheritance and composition. Use random values.

---

## 📋 Tasks

### ✅ Set up the race

Set all the participants, constants, and random elements needed to start the race.

The 10 steamships, 10 sailboats, and 10 submarines are created in the `main` method.

---

## 🏁 Criteria

### Race (`OceanRace`)

The race object must store all the racers and allow the user to register them from outside. One race lasts **50 days**.

- Register a steamship, sailboat, or submarine into the race with a method named `registerRacer()`.
- Race simulation can be done by `simulateRace()`. It does the following:
  - Calls `moveForADay()` on every vehicle 50 times.
  - Sets whether there is a storm for every day.
- The `printRaceResults()` method prints the **name**, **traveled distance**, and **type** of each vehicle.
- It is possible to check if there is an active oil slick for the current day of the race, using `boolean isOilSlickActive()`. It returns `true` when there is a broken-down submarine on the track.

---

### Weather (`OceanWeather`)

Implement an ability to check the weather during the current day of the race and set a new random weather for the next day.

- The `advance()` method sets the weather with a **30% chance of a storm**.
- The `isStormy()` method returns `true` if it is currently stormy.

---

### Steamship (`Steamship`)

Steamships have imaginative names. Create a list of possible name words (e.g. Iron, Silver, Crimson, Shadow, Storm, Pearl, Golden, Ghost, Thunder, Copper + Whale, Anchor, Tide, Wave, Horizon, Drift, Wake, Fleet, Bow, Current) and **pick two at random** for each instance.

Steamships are careful and slow down when there is an oil slick on the track.

| Property / Method | Description |
|---|---|
| `name` | Two random words from the name list combined |
| `normalSpeed` | Random number between **80–110 km/day** (set in constructor) |
| `actualSpeed` | Current speed: max **75 km/day** if oil slick is active, otherwise `normalSpeed` |
| `distanceTraveled` | The summarized distance traveled in the race so far |
| `prepareForLap()` | Sets up the actual speed for the current day |
| `moveForADay()` | Simulates one day of racing, increasing the distance traveled |

---

### Sailboat (`Sailboat`)

Sailboats are fast, but navigating in a storm is dangerous, so they must slow down in bad weather. They do not care about broken-down submarines.

Sailboats are named `"Sailboat 1"`, `"Sailboat 2"`, `"Sailboat 3"`, and so on. This is a unique value based on **creation order**, stored in the `name` property.

| Property / Method | Description |
|---|---|
| `name` | `"Sailboat N"` – unique, based on creation order |
| `actualSpeed` | Normally **100 km/day**; during a storm, slows down by a random value between **5 and 50 km/day** |
| `distanceTraveled` | The summarized distance traveled in the race so far |
| `prepareForLap()` | Sets up the actual speed for the current day |
| `moveForADay()` | Simulates one day of racing, increasing the distance traveled |

---

### Submarine (`Submarine`)

Submarines are real powerhouses, but their intricate engines are prone to failure. When they break down, they release an oil slick that forces other vessels to slow down.

Submarine captains are boring — they name their submarines **random numbers between 0 and 1000**.

| Property / Method | Description |
|---|---|
| `name` | Random number between 0–1000 |
| `actualSpeed` | **100 km/day**, or **0** when broken down |
| `distanceTraveled` | The summarized distance traveled in the race so far |
| `prepareForLap()` | **5% chance of breaking down for 2 days**; cannot break down again during repair |
| `moveForADay()` | Simulates one day of racing, increasing the distance traveled |

---

## 💡 Hints

**Inheritance:** Notice that `Steamship`, `Sailboat`, and `Submarine` share many similarities (`distanceTraveled`, `moveForADay`, etc.). Use inheritance to abstract away the common parts into a shared `Vessel` base class.

**Random values:** Use the built-in `Random` class to generate random numbers. Consider implementing a custom utility class (e.g. `Dice`) around it to handle ranged draws and percentage-based probabilities in a consistent way.

**Object communication:** The actual speed of a vehicle sometimes depends on the state of other vehicles or on contextual features, such as the weather or an oil slick. But the speed-setting logic needs to be encapsulated inside the vehicle classes — it cannot be set from the outside. Think about how a specific vehicle can access such contextual information. This is a question of necessary communication between objects!

---

## 🗂️ Suggested class structure

```
Vessel (abstract base class)
├── Steamship
├── Sailboat
└── Submarine

OceanRace
└── OceanWeather (composition)

Dice (utility class)
```

---

## 📊 Expected output (example)

```
=== RACE RESULTS ===
Iron Whale         | Steamship   | 4821 km
Sailboat 3         | Sailboat    | 4750 km
742                | Submarine   | 4600 km
Silver Tide        | Steamship   | 4590 km
...
```
