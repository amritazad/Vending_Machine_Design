# Vending_Machine_Design
Design a vending machine system

FUNCTIONAL REQUIREMENTS
(List what the system must do. Be specific.)
  e.g. "The machine should dispense the selected product and return change"

1. Browse available products with price and stock per slot
2. Select a product and insert money (coins + notes of various denominations)
3. Dispense item when inserted amount ≥ price and slot is non-empty
4. Return correct change from the machine's cash inventory
5. Allow customer to top up or cancel/refund mid-transaction
6. Fail gracefully if item is out of stock or exact change unavailable (refund)
7. Operator can restock slots, add new products with pricing, and replenish cash inventory

NON-FUNCTIONAL REQUIREMENTS
(Performance, concurrency, extensibility)

1. One transaction at a time (no concurrent purchases)
2. Extensible for new payment methods and product types
3. Deterministic change-making — fail cleanly when change unavailable

ENTITIES:
(List each entity with its key attributes)
  e.g.  
  e.g. Slot: code, product, quantity
VendingMachine: Slot, UserInterface, State, ItemDispatcher, PaymentService, OperatorServices
Slot: code, quantity, reference to Product
Product: id, name, price, expiry
Transaction: totalOrderAmount, totalPaidAmount, paymentMode, state
CashInventory: list of map of note->count, list of map of coin→count
PaymentService (Strategy): CashPayment, OnlinePayment, SplitPayment
CashPayment: CashCollector
CashCollector
Operator: Slots, CashInventory, Product

RELATIONSHIPS:
(has-a, has-many, uses-a, is-a)
  e.g. VendingMachine has-many Slot
VendingMachine has-many Slots
VendingMachine has-a CashDispatcher
VendingMachine has-a State
VendingMachine uses-a PaymentService
Slot has-a Product
CashDispatcher uses-a CashInventory
Operator uses-a CashInventory 
Operator uses-many Slots
SplitPayment uses-many PaymentService

DESIGN PATTERNS:
(Which patterns you'll use and why)
  e.g. State — machine behavior differs by Idle / Collecting / Dispensing
  State — machine behavior differs by Idle / Collecting / Dispensing
  Strategy — PaymentService (Cash, Online, Split) to support different payment mode