# Punto 1
### Tabla de evaluación lógica (condiciones con número)

| Número | número > 10 (p) | número < 50 (q) | p ∧ q |
|---------|------------------|------------------|--------|
| 23      | V                | V                | V      |
| 55      | V                | F                | F      |
| 40      | V                | V                | V      |
| 2       | F                | V                | F      |
| 70      | V                | F                | F      |
***
# Punto 2
### Tabla de evaluación lógica (edad y nacionalidad)

| Edad | Nacionalidad | edad >= 18 (p) | nacionalidad = 'colombiana' (q) | p ∧ q |
|------|---------------|----------------|----------------------------------|--------|
| 20   | colombiano    | V              | V                                | V      |
| 18   | americano     | V              | F                                | F      |
| 15   | colombiano    | F              | V                                | F      |
| 25   | americano     | V              | F                                | F      |
| 12   | colombiano    | F              | V                                | F      |
***
# Punto 3
### Tabla de evaluación lógica (comparación de número)

| Número | número < 20 (p) | número > 40 (q) | p ∨ q |
|---------|------------------|------------------|--------|
| 38      | F                | F                | F      |
| 50      | F                | V                | V      |
| 25      | F                | F                | F      |
| 15      | V                | F                | V      |
| 32      | F                | F                | F      |
***
# Punto 4
### Tabla de evaluación lógica (nota y asistencia)

| Nota | Asistencia | nota >= 3.0 (p) | asistencia >= 80% (q) | p ∧ q |
|------|-------------|------------------|------------------------|--------|
| 2.8  | 75%         | F                | F                      | F      |
| 3.8  | 90%         | V                | V                      | V      |
| 3.5  | 80%         | V                | V                      | V      |
| 4.0  | 60%         | V                | F                      | F      |
| 4.8  | 75%         | V                | F                      | F      |


# Punto 5
### Tabla de años y condiciones lógicas (cálculo de año bisiesto)

| Año  | año % 4 == 0 (p) | año % 100 != 0 (q) | (p ∨ q) | año % 400 == 0 (r) | (p ∨ q) ∨ (r) |
|------|------------------|--------------------|----------|--------------------|----------------|
| 2010 | F                | F                  | F        | F                  | F              |
| 2021 | F                | F                  | F        | F                  | F              |
| 2012 | V                | F                  | V        | F                  | V              |
| 2000 | V                | V                  | V        | V                  | V              |
| 2018 | F                | F                  | F        | F                  | F              |
***