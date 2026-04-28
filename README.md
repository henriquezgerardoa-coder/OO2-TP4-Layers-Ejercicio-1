
Dependencias entre tus paquetes
   ar.unrn.tp4 (el paquete raíz, donde está Main) depende de:
   ar.unrn.tp4.application
   ar.unrn.tp4.infra
   ar.unrn.tp4.model
   ar.unrn.tp4.ui
   (y de paquetes estándar de Java)
   El "composition root" debe conocer todas las capas para armar el wiring.
   
ar.unrn.tp4.application depende solo de:
   ar.unrn.tp4.model
   java.lang
   la capa de aplicación solo depende del modelo (dominio).
   
ar.unrn.tp4.infra depende solo de:
   ar.unrn.tp4.model
   java.lang, java.sql, java.util
   la infraestructura implementa interfaces del modelo, pero no depende de la UI ni de la aplicación.

ar.unrn.tp4.model depende solo de:
   java.lang, java.util
   El modelo es puro, sin dependencias a otras capas propias.
   
ar.unrn.tp4.ui depende de:
   ar.unrn.tp4.application
   ar.unrn.tp4.model
   java.awt, javax.swing, etc.
   la UI depende de la aplicación y del modelo, pero no de infraestructura.

En resumen: 

     [ui] ──→ [application] ──→ [model] ←── [infra]
      ↑
    [Main] (composition root) conoce todas