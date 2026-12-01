<img width="569" height="402" alt="EX6 (3)" src="https://github.com/user-attachments/assets/9fa9be3f-96ca-429a-b2fc-d7126abab858" /># EXERCICE 1
# PARTIE A 
<img width="286" height="223" alt="Partie A" src="https://github.com/user-attachments/assets/229a0a33-256d-42a2-93c0-db8aa959ecf1" />

# PARTIE B 
<img width="419" height="286" alt="Partie B" src="https://github.com/user-attachments/assets/c0222d7c-c877-48f9-a9a9-cfeebc63197d" />

# PARTIE C
<img width="292" height="235" alt="PARTIE C" src="https://github.com/user-attachments/assets/6480909f-0391-4fb8-ac7d-80cc79ec80d3" />

# PARTIE D
<img width="383" height="351" alt="PARTIE D" src="https://github.com/user-attachments/assets/63244e04-a717-401e-9c0a-ed3bb17182da" />

# PARTIE E
<img width="284" height="318" alt="PARTIE E" src="https://github.com/user-attachments/assets/0b4e4907-48e5-4a1f-8303-0e14f479d997" />

# EXERCICE 2 
# PARTIE A 
<img width="370" height="346" alt="EX2 PART A" src="https://github.com/user-attachments/assets/7f46fba1-d73b-42d1-8117-dc711311f2ac" />

# PARTIE B
<img width="198" height="212" alt="EXERCICE2 PART B" src="https://github.com/user-attachments/assets/91a336ff-8867-48a1-a65e-534af09b53de" />

# EXERCICE 3
# PARTIE A 
<img width="937" height="432" alt="ex3 PART A" src="https://github.com/user-attachments/assets/501fe4bb-89fb-44ff-83fb-d4b37bb995f2" />

# PARTIE 4 
<img width="938" height="392" alt="EX 3 PART 4 (1)" src="https://github.com/user-attachments/assets/6bf2789f-8f28-444e-acae-9eca638800e1" />
<img width="932" height="291" alt="EX 3 PART 4 (2)" src="https://github.com/user-attachments/assets/c563d77d-dc1e-451f-a8cc-616576634f8a" />

# EXERCICE 4
<img width="362" height="152" alt="ex4" src="https://github.com/user-attachments/assets/5c0b833b-0b48-4dc5-8b65-a6920002bf23" />


1. Que se passe-t-il si le montant demandé dans withdraw est 25000 au lieu de 15000 ?
Le thread withdraw attend indéfiniment. Le dépôt de 10000 porte le solde à 20000, ce qui reste insuffisant. Grâce au while, il vérifie la condition, voit qu'elle est toujours fausse et se remet en attente.

2. Que se passe-t-il si l'ordre d'appel des threads change (plusieurs dépôts, plusieurs retraits) ?
Avec un seul retrait et un seul dépôt, le solde final est toujours 5000. Avec plusieurs threads, utiliser notify() peut réveiller le mauvais thread (fausse alerte). Il faut alors utiliser notifyAll() pour que tous vérifient la condition.

3. Pourquoi la méthode withdraw doit-elle être synchronized pour que wait() fonctionne correctement ?
Car wait() exige que le thread possède le verrou (moniteur) de l'objet. Sans synchronized, le programme lève une exception IllegalMonitorStateException. Cela évite aussi de perdre le signal notify().

4. Dans quels cas notifyAll() serait plus approprié que notify() ?
Dès qu'il y a plusieurs threads en attente sur le même verrou. notify() en réveille un au hasard, ce qui peut bloquer le programme. notifyAll() les réveille tous pour qu'ils revérifient la condition.


# EXERCICE 5

<img width="320" height="140" alt="Ex 5" src="https://github.com/user-attachments/assets/f737f9ae-8921-4e07-8f82-cafe5571390d" />
1. Pourquoi une boucle while et pas un simple if ?
Un thread peut se réveiller sans raison (spurious wakeup) ou être réveillé par un autre événement. Le while force le thread à re-vérifier si la condition (train présent + places dispo) est toujours vraie après son réveil.

2. Que se passe-t-il si wait() est appelé hors d'un bloc synchronized ?
Le programme plante immédiatement avec une exception IllegalMonitorStateException. Le thread doit posséder le verrou de l'objet pour pouvoir attendre dessus.

3. Quel est le rôle exact de l'objet Gare ?
C'est le moniteur partagé (le verrou). Toutes les méthodes synchronized de la gare utilisent l'objet Gare lui-même comme verrou. Il permet de protéger l'état partagé (trainPresent, placesDispo) des accès concurrents.

4. Dans quels cas notifyAll() est-il plus adapté que notify() ?
Quand plusieurs threads attendent sur le même verrou. notify() en réveille un au hasard (risque de réveiller le mauvais et de bloquer le programme). notifyAll() les réveille tous pour qu'ils vérifient la condition à tour de rôle.

5. Comment adapter ce schéma à d'autres scénarios ?
C'est le modèle Producteur/Consommateur. Une Gare peut devenir un Restaurant (les clients attendent une table), un Parking (les voitures attendent une place) ou une File d'attente. Il suffit de remplacer les booléens/entiers par l'état de la ressource partagée.


# EXERCICE 6 
<img width="395" height="407" alt="EX6 (2)" src="https://github.com/user-attachments/assets/249f89f7-d0dc-44e1-9f56-645ca62c5c5c" />
<img width="569" height="402" alt="EX6 (3)" src="https://github.com/user-attachments/assets/8ea29ac0-b70d-4a7a-b119-47d3c1efa4b4" />
<img width="451" height="390" alt="EX6 (5)" src="https://github.com/user-attachments/assets/1f84766c-687b-4ed2-8abe-f5659e2e787d" />
<img width="443" height="407" alt="EX6 (4)" src="https://github.com/user-attachments/assets/6e5892a8-65c3-41ab-adc9-90ce8947d1c9" />
<img width="451" height="390" alt="EX6 (5)" src="https://github.com/user-attachments/assets/5b39b534-92c5-4290-8012-03eb87d87e18" />
<img width="503" height="298" alt="EX6 (6)" src="https://github.com/user-attachments/assets/66995557-9f28-4538-8a1d-eeb485d692a2" />


1. Pourquoi tester capacity == 0 dans une boucle while et non un if ?
Parce que plusieurs voitures peuvent être réveillées en même temps par un notifyAll(), mais une seule place s'est libérée. Le while force chaque voiture réveillée à revérifier s'il y a vraiment de la place avant d'entrer (évite que capacity devienne négatif).

2. Que se passe-t-il si plusieurs voitures se réveillent après un notifyAll() alors qu'une seule place s'est libérée ?
La première voiture qui obtient le verrou entre et passe capacity à 0. Les autres, en se réveillant, revérifient le while, voient que capacity == 0, et se remettent en attente avec wait(). (S'il n'y avait pas de while, elles entreraient toutes et le parking exploserait).

3. Sur quel objet portent wait() et notifyAll() dans ce TP ?
Sur l'instance de CarPark elle-même (le mot-clé this). C'est l'objet qui sert de moniteur partagé et qui détient le verrou.

4. Quel est l'impact de la durée de sleep() dans Cars.run() sur le taux d'occupation ?
Un sleep() court (ex: 1s) libère vite les places, le parking se vide souvent et peu de voitures attendent. Un sleep() long (ex: 10s ou 20s) sature le parking : les voitures restent garées, et celles qui arrivent s'accumulent en attente dehors.

5. Comment réutiliser ce schéma pour d'autres ressources limitées ?
C'est le même principe qu'un sémaphore ou d'un pool. On remplace CarPark par un Restaurant (tables limitées), un Ascenseur (poids/personnes max), ou un ConnectionPool (connexions à une base de données). L'état partagé (capacity) et les méthodes acquire() / release() (ici arrive() / depart()) restent exactement les mêmes.
