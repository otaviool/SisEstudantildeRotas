<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<nav class="bg-gradient-to-r from-blue-600 to-blue-700 text-white shadow-md px-6 py-4 flex justify-between items-center mb-8 rounded-b-xl">
    <div class="flex items-center space-x-2">
        <span class="text-2xl">🚍</span>
        <span class="text-xl font-bold tracking-wide">Estudantil</span>
    </div>
    
    <div class="flex items-center space-x-1 font-medium">
        <a href="${pageContext.request.contextPath}/rotas?action=list" 
           class="hover:bg-blue-500/50 px-4 py-2 rounded-lg transition-all duration-200 flex items-center gap-2">
           🗺️ Gestão de Rotas
        </a>
    </div>

    <div>
        <a href="${pageContext.request.contextPath}/logout" 
           class="bg-red-500 hover:bg-red-600 px-4 py-2 rounded-lg text-sm font-semibold shadow transition-all duration-200 inline-block text-center">
           🚪 Sair
        </a>
    </div>
</nav>