# Análisis de Pruebas Caja Negra - CalculadoraTarifaEnvio

## 4.a. Clases de Equivalencia

Para el método `calcularTarifa(int numPaquetes, double costeBase)`:

### Parámetro numPaquetes (entero):

**Clases Válidas:**
- CE1: [0, 5] - Sin descuento
- CE2: [6, 10] - 5% descuento  
- CE3: [11, 20] - 15% descuento
- CE4: [21, ∞) - 25% descuento

**Clases No Válidas:**
- CE5: (-∞, -1] - Números negativos

### Parámetro costeBase (double):

**Clases Válidas:**
- CE6: [0, ∞) - Costes positivos o cero

**Clases No Válidas:**
- CE7: (-∞, -0.0001) - Costes negativos

### Total de particiones:
- **7 clases de equivalencia** (4 válidas + 3 no válidas)

## 4.b. Valores Límite y Casos de Prueba

### Para numPaquetes:

**Límites CE1 (sin descuento):**
- -1 (no válido - límite inferior)
- 0 (válido - límite inferior)
- 5 (válido - límite superior)
- 6 (válido - límite inferior siguiente clase)

**Límites CE2 (5% descuento):**
- 5 (válido - límite inferior)
- 6 (válido - límite inferior)
- 10 (válido - límite superior)
- 11 (válido - límite inferior siguiente clase)

**Límites CE3 (15% descuento):**
- 10 (válido - límite inferior)
- 11 (válido - límite inferior)
- 20 (válido - límite superior)
- 21 (válido - límite inferior siguiente clase)

**Límites CE4 (25% descuento):**
- 20 (válido - límite inferior)
- 21 (válido - límite inferior)
- 100 (válido - valor representativo)

**Límites CE5 (no válido):**
- -1 (no válido)
- -100 (no válido)

### Para costeBase:

**Límites CE6 (válido):**
- -0.0001 (no válido)
- 0 (válido - límite inferior)
- 0.01 (válido)
- 100 (válido - valor representativo)

**Límites CE7 (no válido):**
- -0.0001 (no válido)
- -100 (no válido)

### Casos de Prueba Seleccionados:

1. **CP1**: numPaquetes=0, costeBase=100 → 100€ (sin descuento)
2. **CP2**: numPaquetes=5, costeBase=100 → 100€ (sin descuento - límite superior)
3. **CP3**: numPaquetes=6, costeBase=100 → 95€ (5% descuento - límite inferior)
4. **CP4**: numPaquetes=10, costeBase=100 → 95€ (5% descuento - límite superior)
5. **CP5**: numPaquetes=11, costeBase=100 → 85€ (15% descuento - límite inferior)
6. **CP6**: numPaquetes=20, costeBase=100 → 85€ (15% descuento - límite superior)
7. **CP7**: numPaquetes=21, costeBase=100 → 75€ (25% descuento - límite inferior)
8. **CP8**: numPaquetes=25, costeBase=100 → 75€ (25% descuento)
9. **CP9**: numPaquetes=-1, costeBase=100 → IllegalArgumentException
10. **CP10**: numPaquetes=10, costeBase=-1 → IllegalArgumentException
11. **CP11**: numPaquetes=-1, costeBase=-1 → IllegalArgumentException
12. **CP12**: numPaquetes=0, costeBase=0 → 0€ (caso borde)
