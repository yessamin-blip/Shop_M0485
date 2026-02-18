package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author yessm
 */
interface Logable {
    
    /**
     *
     * @param user
     * @param pw
     * @return
     */
    boolean login(int user, String pwd);
    
}
