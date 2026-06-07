<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <title>${empty rota ? 'Nova Rota' : 'Editar Rota'} - Estudantil</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-50 font-sans text-gray-800 antialiased min-h-screen">

    <%@ include file="header.jsp" %>

    <main class="max-w-xl mx-auto px-4 pb-12 mt-6">

        <c:if test="${not empty sessionScope.flash}">
            <div class="mb-4 p-4 bg-green-50 border border-green-200 text-green-700 rounded-lg flex items-center gap-2 shadow-sm">
                <span>✅</span> ${sessionScope.flash}
            </div>
            <c:remove var="flash" scope="session"/>
        </c:if>

        <c:if test="${not empty erro}">
            <div class="mb-4 p-4 bg-red-50 border border-red-200 text-red-700 rounded-lg flex items-center gap-2 shadow-sm">
                <span>⚠️</span> ${erro}
            </div>
        </c:if>

        <div class="bg-white rounded-xl shadow-md border border-gray-100 p-8">
            
            <h2 class="text-2xl font-bold text-gray-900 mb-6 border-b pb-3">
                <c:choose>
                    <c:when test="${not empty rota}">Editar Rota</c:when>
                    <c:otherwise>Nova Rota</c:otherwise>
                </c:choose>
            </h2>
            
            <form action="${pageContext.request.contextPath}/rotas" method="post" class="space-y-5">
                
                <input type="hidden" name="action" value="${empty rota ? 'insert' : 'update'}" />
                <c:if test="${not empty rota}">
                    <input type="hidden" name="id" value="${rota.id}" />
                </c:if>

                <div>
                    <label class="block text-sm font-semibold text-gray-700 mb-1">Nome da Rota</label>
                    <input type="text" name="nome" value="${rota.nome}" required
                           class="w-full px-4 py-2.5 rounded-lg border border-gray-300 focus:ring-2 focus:ring-blue-500 focus:border-blue-500 outline-none transition-all">
                </div>

                <div class="grid grid-cols-2 gap-4">
                    <div>
                        <label class="block text-sm font-semibold text-gray-700 mb-1">Horário (HH:mm)</label>
                        <input type="time" name="horarioPartida" value="${rota.horarioPartida}"
                               class="w-full px-4 py-2 rounded-lg border border-gray-300 focus:ring-2 focus:ring-blue-500 focus:border-blue-500 outline-none transition-all">
                    </div>
                    <div>
                        <label class="block text-sm font-semibold text-gray-700 mb-1">Capacidade Máxima</label>
                        <input type="number" name="capacidadeMaxima" value="${rota.capacidadeMaxima}" min="0"
                               class="w-full px-4 py-2 rounded-lg border border-gray-300 focus:ring-2 focus:ring-blue-500 focus:border-blue-500 outline-none transition-all">
                    </div>
                </div>

                <div>
                    <label class="block text-sm font-semibold text-gray-700 mb-1">Veículo</label>
                    <select name="idVeiculo" class="w-full px-4 py-2.5 bg-white rounded-lg border border-gray-300 focus:ring-2 focus:ring-blue-500 focus:border-blue-500 outline-none transition-all">
                        <option value="">-- selecione --</option>
                        <c:forEach var="v" items="${veiculos}">
                            <option value="${v.id}" <c:if test="${not empty rota and rota.idVeiculo == v.id}">selected</c:if>>
                                ${v.modelo} - ${v.placa}
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <div class="flex items-center space-x-3 pt-2">
                    <input type="checkbox" id="ativa" name="ativa" <c:if test="${rota.ativa}">checked</c:if>
                           class="w-5 h-5 text-blue-600 border-gray-300 rounded focus:ring-blue-500 cursor-pointer">
                    <label for="ativa" class="text-sm font-medium text-gray-700 cursor-pointer select-none">Rota Ativa</label>
                </div>

                <div class="flex items-center justify-end space-x-3 pt-4 border-t border-gray-100">
                    <a href="${pageContext.request.contextPath}/rotas?action=list" 
                       class="px-5 py-2.5 text-sm font-medium text-gray-600 hover:text-gray-800 hover:bg-gray-100 rounded-lg transition-all">
                        Voltar
                    </a>
                    <button type="submit" 
                            class="px-6 py-2.5 bg-blue-600 hover:bg-blue-700 text-white text-sm font-semibold rounded-lg shadow-md hover:shadow-lg transition-all">
                        Salvar
                    </button>
                </div>
            </form>
        </div>
    </main>

</body>
</html>