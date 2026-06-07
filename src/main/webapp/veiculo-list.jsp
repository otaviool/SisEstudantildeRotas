<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <title>Gestão de Veículos - Estudantil</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-50 font-sans text-gray-800 antialiased min-h-screen">

    <%@ include file="header.jsp" %>

    <main class="max-w-5xl mx-auto px-4 pb-12">
        
        <c:if test="${not empty sessionScope.flash}">
            <div class="mb-6 p-4 bg-green-50 border border-green-200 text-green-700 rounded-xl flex items-center gap-2 shadow-sm animate-fade-in">
                <span>✅</span> ${sessionScope.flash}
            </div>
            <c:remove var="flash" scope="session"/>
        </c:if>

        <div class="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4 mb-6">
            <div>
                <h2 class="text-2xl font-bold text-gray-900">Frota de Veículos</h2>
                <p class="text-sm text-gray-500">Gerencie os micro-ônibus e veículos cadastrados no sistema Estudantil.</p>
            </div>
            <a href="${pageContext.request.contextPath}/veiculos?action=new" 
               class="inline-flex items-center gap-2 bg-blue-600 hover:bg-blue-700 text-white font-semibold px-4 py-2.5 rounded-xl shadow transition-all text-sm">
                ➕ Novo Veículo
            </a>
        </div>

        <div class="bg-white rounded-xl shadow-md border border-gray-100 overflow-hidden">
            <div class="overflow-x-auto">
                <table class="w-full text-left border-collapse">
                    <thead>
                        <tr class="bg-gray-50 border-b border-gray-100 text-xs font-semibold text-gray-600 uppercase tracking-wider">
                            <th class="px-6 py-4 w-20">ID</th>
                            <th class="px-6 py-4">Modelo / Descrição</th>
                            <th class="px-6 py-4 w-44">Placa</th>
                            <th class="px-6 py-4 w-48 text-center">Ações</th>
                        </tr>
                    </thead>
                    <tbody class="divide-y divide-gray-100 text-sm">
                        <c:forEach var="v" items="${veiculos}">
                            <tr class="hover:bg-gray-50/70 transition-colors">
                                <td class="px-6 py-4 font-mono text-gray-400">#${v.id}</td>
                                <td class="px-6 py-4 font-semibold text-gray-900">${v.modelo}</td>
                                <td class="px-6 py-4">
                                    <span class="bg-gray-100 text-gray-800 font-mono text-xs px-2.5 py-1 rounded-md border border-gray-200">
                                        ${v.placa}
                                    </span>
                                </td>
                                <td class="px-6 py-4">
                                    <div class="flex items-center justify-center space-x-3">
                                        <a href="${pageContext.request.contextPath}/veiculos?action=edit&id=${v.id}" 
                                           class="text-blue-600 hover:text-blue-800 font-medium hover:underline transition-all">
                                            Editar
                                        </a>
                                        <span class="text-gray-300">|</span>
                                        <a href="${pageContext.request.contextPath}/veiculos?action=delete&id=${v.id}" 
                                           onclick="return confirm('Tem certeza que deseja excluir este veículo?');"
                                           class="text-red-500 hover:text-red-700 font-medium hover:underline transition-all">
                                            Excluir
                                        </a>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                        
                        <c:if test="${empty veiculos}">
                            <tr>
                                <td colspan="4" class="px-6 py-10 text-center text-gray-400">
                                    Nenhum veículo cadastrado no momento.
                                </td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>

    </main>

</body>
</html>