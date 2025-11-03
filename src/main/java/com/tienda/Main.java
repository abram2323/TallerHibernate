package com.tienda;

import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProductDAO productDAO = new ProductDAO();

        try {
            System.out.println("=== 🧾 SISTEMA DE GESTIÓN DE INVENTARIO ===\n");

            // 1️⃣ MOSTRAR TODOS LOS PRODUCTOS
            System.out.println("1. Productos en inventario:");
            List<Product> products = productDAO.getAllProducts();
            for (Product p : products) {
                System.out.println("   - " + p);
            }

            // 2️⃣ CREAR NUEVO PRODUCTO (con validación)
            System.out.println("\n2. Creando nuevo producto...");
            try {
                // 🔴 Cambia los valores si quieres probar diferentes escenarios
                Product newProduct = new Product("Bicicleta vintage", -200.00, 2, "Deportes", "Bicicleta clásica en buen estado");
                Product createdProduct = productDAO.addProduct(newProduct);
                System.out.println("    Producto creado: " + createdProduct);
            } catch (IllegalArgumentException e) {
                System.out.println("    Error: " + e.getMessage());
            }

            // 3️⃣ BUSCAR PRODUCTO POR ID
            System.out.println("\n3. Buscando producto por ID...");
            int idBuscado = 1; // cambia este ID para buscar otro producto
            Product foundProduct = productDAO.getProductById(idBuscado);
            if (foundProduct != null) {
                System.out.println("    Producto encontrado: " + foundProduct);
            } else {
                System.out.println("    No se encontró el producto con ID " + idBuscado);
            }

            // 4️⃣ ACTUALIZAR PRODUCTO
            System.out.println("\n4. Actualizando producto...");
            try {
                if (foundProduct != null) {
                    foundProduct.setPrice(180.00); // cambia el precio
                    foundProduct.setStock(1);       // cambia el stock
                    boolean updated = productDAO.updateProduct(foundProduct);
                    if (updated) {
                        System.out.println("    Producto actualizado correctamente.");
                    } else {
                        System.out.println("    No se pudo actualizar el producto.");
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("    Error al actualizar: " + e.getMessage());
            }

            // 5️⃣ VERIFICAR CAMBIOS
            System.out.println("\n5. Verificando cambios...");
            if (foundProduct != null) {
                Product updatedProduct = productDAO.getProductById(foundProduct.getId());
                System.out.println("    Producto actualizado: " + updatedProduct);
            }

            // 6️⃣ ELIMINAR PRODUCTO
            System.out.println("\n6. Eliminando producto...");
            try {
                int idAEliminar = 27; // cambia este ID por el producto que quieras borrar
                boolean deleted = productDAO.deleteProduct(idAEliminar);

                if (deleted) {
                    System.out.println("    Producto con ID " + idAEliminar + " eliminado correctamente.");
                } else {
                    System.out.println("    No se encontró ningún producto con ID " + idAEliminar + ".");
                }
            } catch (SQLException e) {
                System.out.println("    Error al eliminar producto: " + e.getMessage());
            }

            // 7️⃣ MOSTRAR INVENTARIO FINAL
            System.out.println("\n7. Inventario actualizado:");
            List<Product> updatedList = productDAO.getAllProducts();
            for (Product p : updatedList) {
                System.out.println("   - " + p);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error de base de datos: " + e.getMessage());
        }
    }
}
