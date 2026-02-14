# PARKING SYSTEM - LAYERED ARCHITECTURE DIAGRAM

## 🏗️ COMPLETE ARCHITECTURE

```
┌─────────────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER (UI)                      │
│                     ParkingUI.java                              │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐          │
│  │ Scanner Input│  │ Display Menu │  │ Show Results │          │
│  └──────────────┘  └──────────────┘  └──────────────┘          │
└──────────────────────────┬──────────────────────────────────────┘
                           │
                    (User selects option)
                           │
                           ▼
┌─────────────────────────────────────────────────────────────────┐
│                  CONTROLLER LAYER                               │
│             ParkingController.java                              │
│  ┌─────────────────────────────────────────────────────────────┐│
│  │ • Validates basic input                                     ││
│  │ • Creates DTOs                                              ││
│  │ • Calls Service methods                                     ││
│  │ • Handles Exceptions                                        ││
│  │ • Returns DTOs to UI                                        ││
│  └─────────────────────────────────────────────────────────────┘│
└──────────────────────────┬──────────────────────────────────────┘
                           │
                    (ParkingRequest DTO)
                           │
                           ▼
┌─────────────────────────────────────────────────────────────────┐
│                   SERVICE LAYER                                 │
│         ParkingServiceImpl implements ParkingService             │
│  ┌─────────────────────────────────────────────────────────────┐│
│  │ ✓ Business Logic                                            ││
│  │   • parkVehicle()                                           ││
│  │   • unparkVehicle()                                         ││
│  │   • checkAvailability()                                     ││
│  │                                                             ││
│  │ ✓ Validation                                               ││
│  │   • Check floor availability                               ││
│  │   • Check duplicate vehicles                               ││
│  │   • Validate ticket                                        ││
│  │                                                             ││
│  │ ✓ Ticket Generation                                        ││
│  │   • Format: F<floor>-<counter>                             ││
│  │   • Track per-floor counters                               ││
│  │                                                             ││
│  │ ✓ Exception Throwing                                       ││
│  │   • SlotNotAvailableException                              ││
│  │   • VehicleAlreadyParkedException                          ││
│  │   • InvalidTicketException                                 ││
│  │   • ParkingException                                       ││
│  └─────────────────────────────────────────────────────────────┘│
└──────────────────────────┬──────────────────────────────────────┘
                           │
            (Calls Repository methods)
                           │
        ┌──────────────────┴──────────────────┐
        │                                     │
        ▼                                     ▼
┌──────────────────────┐          ┌──────────────────────┐
│ REPOSITORY LAYER 1   │          │ REPOSITORY LAYER 2   │
│  SlotRepository      │          │ TicketRepository     │
├──────────────────────┤          ├──────────────────────┤
│ Interface:           │          │ Interface:           │
│ • findVacantSlot()   │          │ • saveTicket()       │
│ • findSlotById()     │          │ • findTicketById()   │
│ • countAvailable()   │          │ • removeTicket()     │
│ • addSlot()          │          │ • isVehicleParked()  │
│                      │          │                      │
│ Implementation:      │          │ Implementation:      │
│ SlotRepositoryImpl    │          │ TicketRepositoryImpl  │
└──────────────────────┘          └──────────────────────┘
        │                                     │
        ▼                                     ▼
┌──────────────────────┐          ┌──────────────────────┐
│  MODEL LAYER 1       │          │  MODEL LAYER 2       │
├──────────────────────┤          ├──────────────────────┤
│ Slot Entity:         │          │ Ticket Entity:       │
│ • slotId             │          │ • ticketId           │
│ • vehicleType        │          │ • slotId             │
│ • isOccupied         │          │ • floorNumber        │
│ • floorNumber        │          │ • vehicleNumber      │
│                      │          │ • vehicleType        │
│ getters/setters      │          │ • entryTime          │
│                      │          │ • exitTime           │
│                      │          │                      │
└──────────────────────┘          │ getters/setters      │
                                  │                      │
                                  └──────────────────────┘

        Additional Models:
        ┌──────────────────────┬──────────────────────┐
        │ Vehicle              │ VehicleType          │
        ├──────────────────────┼──────────────────────┤
        │ • vehicleType        │ TWO_WHEELER          │
        │ • vehicleNumber      │ FOUR_WHEELER         │
        └──────────────────────┴──────────────────────┘
```

---

## 🔄 DATA FLOW EXAMPLE: PARKING A VEHICLE

```
USER INTERACTION:
┌─────────────────────────────────────────┐
│ 1. User enters vehicle type (2/4)       │
│ 2. User enters floor number             │
│ 3. User enters vehicle number           │
└─────────────────────────────────────────┘
           │
           ▼
┌─────────────────────────────────────────┐
│ UI LAYER (ParkingUI)                    │
│ • Reads Scanner input                   │
│ • Creates ParkingRequest DTO            │
│ • Calls controller.parkVehicle()        │
└─────────────────────────────────────────┘
           │ (ParkingRequest)
           ▼
┌─────────────────────────────────────────┐
│ CONTROLLER (ParkingController)          │
│ • Receives ParkingRequest               │
│ • Calls service.parkVehicle()           │
│ • Catches exceptions                    │
│ • Converts to TicketResponse DTO        │
└─────────────────────────────────────────┘
           │ (Business Logic)
           ▼
┌─────────────────────────────────────────┐
│ SERVICE (ParkingServiceImpl)             │
│ • Check floor validity                  │
│ • Check vehicle not already parked      │
│ • Call repository to find vacant slot   │
│ • If not found: throw exception         │
│ • Generate ticket ID (F1-1 format)      │
│ • Call repository to save ticket        │
│ • Return success                        │
└─────────────────────────────────────────┘
           │
    ┌──────┴──────┐
    │             │
    ▼             ▼
REPOSITORY 1   REPOSITORY 2
Find Vacant    Save Ticket
Slot           to Storage
    │             │
    ▼             ▼
MODEL: Slot    MODEL: Ticket
(Updated)      (Stored)
    │             │
    └──────┬──────┘
           ▼
┌─────────────────────────────────────────┐
│ SERVICE returns TicketResponse           │
└─────────────────────────────────────────┘
           │
           ▼
┌─────────────────────────────────────────┐
│ CONTROLLER returns TicketResponse       │
└─────────────────────────────────────────┘
           │
           ▼
┌─────────────────────────────────────────┐
│ UI LAYER displays formatted response    │
│ "Ticket id: F1-1"                       │
│ "Slot id: 5"                            │
│ "Vehicle: AB12CD"                       │
└─────────────────────────────────────────┘
```

---

## 🎯 DATA FLOW EXAMPLE: EXCEPTION HANDLING

```
INVALID FLOOR NUMBER:
┌──────────────┐
│ User enters  │
│ floor 9      │
│ (max: 3)     │
└──────────────┘
       │
       ▼
┌──────────────────────────┐
│ UI → Controller          │
│ ParkingRequest(9, ...)   │
└──────────────────────────┘
       │
       ▼
┌──────────────────────────┐
│ SERVICE LAYER            │
│ Checks: 9 < 1 or 9 > 3? │
│ YES! Throw exception     │
└──────────────────────────┘
       │
       ▼
┌──────────────────────────┐
│ ParkingException         │
│ "Invalid floor: 9"       │
└──────────────────────────┘
       │ (propagates up stack)
       ▼
┌──────────────────────────┐
│ CONTROLLER catches it    │
│ try-catch block          │
└──────────────────────────┘
       │
       ▼
┌──────────────────────────┐
│ UI displays to user      │
│ "✗ Invalid floor: 9"    │
│ Returns to menu          │
└──────────────────────────┘
```

---

## 🔐 LAYER RESPONSIBILITIES

```
UI LAYER                      NEVER
├─ ✓ Read user input          • Business logic
├─ ✓ Display menus            • Data access
├─ ✓ Format output            • Exception throwing
└─ ✓ Handle user flow         • Direct model manipulation

CONTROLLER LAYER              NEVER
├─ ✓ Receive requests         • Business logic decisions
├─ ✓ Create DTOs              • Direct database access
├─ ✓ Call service             • UI operations
└─ ✓ Catch exceptions         • Data storage

SERVICE LAYER                 NEVER
├─ ✓ Business logic           • Console output
├─ ✓ Validation               • UI operations
├─ ✓ Call repositories        • Direct HTTP calls
├─ ✓ Throw exceptions         • User input reading
└─ ✓ Process data             

REPOSITORY LAYER              NEVER
├─ ✓ Data access              • Business logic
├─ ✓ CRUD operations          • UI operations
├─ ✓ Data storage             • Decisions
└─ ✓ Data retrieval           

MODEL LAYER                   NEVER
├─ ✓ Data fields              • Logic
└─ ✓ Getters/Setters         • Business rules
```

---

## 🎛️ DTO FLOW

```
INPUT:
┌────────────────┐
│ ParkingRequest │  (From UI to Service)
├────────────────┤
│ • floorNumber  │
│ • vehicleType  │
│ • vehicleNumber│
└────────────────┘

INTERNAL:
┌────────────────┐
│ Ticket Model   │  (Service only)
├────────────────┤
│ • ticketId     │
│ • slotId       │
│ • floorNumber  │
│ • vehicleNumber│
│ • entryTime    │
│ • exitTime     │
└────────────────┘

OUTPUT:
┌────────────────┐
│ TicketResponse │  (From Service to UI)
├────────────────┤
│ • ticketId     │
│ • slotId       │
│ • floorNumber  │
│ • vehicleNumber│
│ • vehicleType  │
│ • entryTime    │
│ • exitTime     │
│ • parkingDuration│
│ • formatForDisplay()│
└────────────────┘
```

---

## 🚦 REQUEST/RESPONSE CYCLE

```
START
  │
  ├─→ UI: Show Menu
  │   User selects: Park Vehicle
  │
  ├─→ UI: Get Inputs
  │   ┌─ Vehicle Type
  │   ├─ Floor Number
  │   └─ Vehicle Number
  │
  ├─→ Create: ParkingRequest DTO
  │
  ├─→ Call: controller.parkVehicle()
  │
  ├─→ CONTROLLER
  │   └─→ Calls: service.parkVehicle()
  │
  ├─→ SERVICE
  │   ├─ Validate input
  │   ├─ Call: repository.findVacantSlot()
  │   ├─ Call: repository.saveTicket()
  │   └─ Return: TicketResponse DTO
  │
  ├─→ CONTROLLER receives response
  │   └─→ Returns to UI
  │
  ├─→ UI receives TicketResponse
  │   └─→ Display: ticket.formatForDisplay()
  │
  └─→ Return to Menu
```

---

## 🔀 ARCHITECTURE COMPARISON

### BEFORE (Monolithic)
```
       UI/Main.java
    ╱        │        ╲
ParkingPlace  │    MultiLevelParking
    ╲        │        ╱
    Mixed Logic & Data
    Hard to Test
    Tightly Coupled
```

### AFTER (Layered)
```
       UI Layer
         │
    Controller
         │
    Service Layer
       ╱    ╲
   Repo1  Repo2
     │      │
  Model   Model
    ✓ Each layer has ONE job
    ✓ Easy to test
    ✓ Loosely coupled
    ✓ Easy to extend
```

---

## 🎯 COMMUNICATION RULES

```
Layer X → Layer Y

UI        → Controller  ✓
UI        → Service     ✗ (must go through controller)
UI        → Repository  ✗ (must go through controller)
UI        → Model       ✗ (only through DTOs)

Controller → Service    ✓
Controller → Repository ✗ (must go through service)
Controller → Model      ✗ (only through DTOs)

Service   → Repository  ✓
Service   → Model       ✓ (for data operations)

Repository → Model      ✓ (CRUD operations)
Repository → Service    ✗ (must return data)
```

---

## ✅ LAYER CHECKLIST

```
UI LAYER (ParkingUI.java)
☑ Only handles user input
☑ Only displays output
☑ Uses Scanner for input
☑ Uses System.out for output
☑ Calls controller methods
☑ No business logic

CONTROLLER LAYER (ParkingController.java)
☑ Recieves requests
☑ Calls service methods
☑ Returns DTOs
☑ No UI code
☑ No business logic
☑ No data access

SERVICE LAYER (ParkingServiceImpl.java)
☑ All business logic
☑ All validation
☑ Calls repositories
☑ Throws exceptions
☑ No UI code
☑ No SQL/database code

REPOSITORY LAYER (SlotRepositoryImpl, TicketRepositoryImpl)
☑ Only data operations
☑ CRUD methods
☑ Works with models
☑ No UI
☑ No business logic

MODEL LAYER
☑ Clean entities
☑ Getters/setters
☑ No methods with logic
☑ No dependencies
```

---

**Clean Architecture Successfully Implemented! 🎉**
