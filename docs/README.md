# Delfinen

## Gruppe 2 Multikulti
| Fornavn | GitHub         |
|---------|----------------|
| Salem   | salo2004002    |
| Carl    | CarlWesterlind |
| Tjark   | Tjark0522      |
| Mathias | Mathias-dat    |
| Visar   | Visar122       |

## How to use 
Requirements: Java 26 and Maven.

Kør Main så for i menuen 

1. CEO

2. Cashier

3. Trainer

0. Stop




### 1. CEO (formand)

| Option | Hvad gør den |
|---|---|
| 1. Add new member | Name and birthdate (`dd-MM-yyyy`). A new member gets status PENDING. A member must have a name. |
| 2. Members list | Number, name, age, junior/senior and activity form (passive, recreational or competitive swimmer). |
| 3. Add competitive swimmer | Creates a competitive swimmer with one or more disciplines (status AKTIVE). |
| 4. Make existing member a competitive swimmer | Member number + disciplines. |
| 5. Remove a competitive swimmer | Member number + new status. The member is kept as a normal member. |
| 6. Change status | Active, Passive or Pending. |

### 2. Cashier (kasserer)

| Option | Hvad gør den |
|---|---|
| 1. List of members | Annual fee for every member. |
| 2. Has paid | Members who have paid, with payment date. |
| 3. Missing payment | Members in arrears: number, name and amount owed. |
| 4. Register payment | Registers that a member has paid. |
| 5. Expected annual income | Sum of all members' annual fees (paid and unpaid). |


### 3. Trainer (træner)

| Option | Hvad gør den |
|---|---|
| 1. Competitive junior | Junior team (under 18) with disciplines. |
| 2. Competitive senior | Senior team (18 and over) with disciplines. |
| 3. Top 5 under every category | Choose a discipline and see top 5 for juniors and seniors (name, time, date). |
| 4. Register training time | Only a new best time per discipline is kept. The trainer is told if the time is not better. |
| 5. Register competition time | Meet name, date, discipline, placement and time. |
| 6. Show swimmer results | Best training time per discipline and all competition results. |