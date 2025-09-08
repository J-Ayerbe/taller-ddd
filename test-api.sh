#!/bin/bash

echo "🚀 Probando API del Catálogo de Productos"
echo "========================================"

BASE_URL="http://localhost:8080"

echo ""
echo "📋 1. Listar productos existentes (datos de ejemplo)"
echo "---------------------------------------------------"
curl -s "${BASE_URL}/productos" | jq '.' || curl -s "${BASE_URL}/productos"

echo ""
echo ""
echo "📝 2. Crear nuevo producto 'Aguacate Hass'"
echo "-------------------------------------------"
RESPONSE=$(curl -s -X POST ${BASE_URL}/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre":"Aguacate Hass",
    "categoria":"FRUTAS",
    "descripcion":"Aguacate Hass de primera calidad",
    "productorId":"PROD-15",
    "tenantId":"ZV-CAUCA-POPAYAN",
    "unidad":"KILO",
    "precio":{"monto":8000,"moneda":"COP"},
    "temporadas":["TODO_EL_ANO"],
    "etiquetas":["fresco","exportacion"],
    "inventario":{"cantidad":50}
  }')

echo "$RESPONSE" | jq '.' || echo "$RESPONSE"

# Extraer ID del producto creado
PRODUCTO_ID=$(echo "$RESPONSE" | grep -o '"productoId":"[^"]*' | cut -d'"' -f4)
echo ""
echo "✅ Producto creado con ID: $PRODUCTO_ID"

echo ""
echo ""
echo "📢 3. Publicar el producto"
echo "-------------------------"
curl -s -X POST ${BASE_URL}/productos/${PRODUCTO_ID}/publicar | jq '.' || curl -s -X POST ${BASE_URL}/productos/${PRODUCTO_ID}/publicar

echo ""
echo ""
echo "🔍 4. Buscar productos por categoría FRUTAS"
echo "-------------------------------------------"
curl -s "${BASE_URL}/productos?categoria=FRUTAS" | jq '.' || curl -s "${BASE_URL}/productos?categoria=FRUTAS"

echo ""
echo ""
echo "📦 5. Ajustar inventario (-10 unidades)"
echo "---------------------------------------"
curl -s -X POST ${BASE_URL}/productos/${PRODUCTO_ID}/inventario/ajustar \
  -H "Content-Type: application/json" \
  -d '{"delta": -10}' | jq '.' || curl -s -X POST ${BASE_URL}/productos/${PRODUCTO_ID}/inventario/ajustar \
  -H "Content-Type: application/json" \
  -d '{"delta": -10}'

echo ""
echo ""
echo "👁️ 6. Consultar producto individual"
echo "-----------------------------------"
curl -s "${BASE_URL}/productos/${PRODUCTO_ID}" | jq '.' || curl -s "${BASE_URL}/productos/${PRODUCTO_ID}"

echo ""
echo ""
echo "🔍 7. Buscar por temporada TODO_EL_ANO"
echo "--------------------------------------"
curl -s "${BASE_URL}/productos?temporada=TODO_EL_ANO" | jq '.' || curl -s "${BASE_URL}/productos?temporada=TODO_EL_ANO"

echo ""
echo ""
echo "✅ ¡Pruebas completadas exitosamente!"
echo "===================================="
