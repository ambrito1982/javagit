/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

/**
 *
 * @author ailsonbrito
 */
class lblAnoAtual {
    private void mostrarAnoAtual() {
    int anoAtual = java.time.LocalDate.now().getYear();
    
    lblAnoAtual.setText(lblAnoAtual "Ano atual: " + anoAtual);
}
    
}
