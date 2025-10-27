<%-- 
    Document   : index
    Created on : Oct 3, 2025, 4:23:15 PM
    Author     : RaulIqbal
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <head>
        <title>Notes</title>
        <script src="https://cdn.tailwindcss.com"></script>
    </head>
    <body class="bg-gray-100 min-h-screen p-8">

        <div class="max-w-4xl mx-auto">
            <h1 class="text-3xl font-bold mb-6 text-center">My Notes</h1>
            <div class="mb-4 text-right">
                <a href="add" class="bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600">+ Add Note</a>
            </div>

            <table class="w-full table-auto bg-white rounded shadow">
                <thead>
                    <tr class="bg-gray-200">
                        <th class="px-4 py-2">Title</th>
                        <th class="px-4 py-2">Content</th>
                        <th class="px-4 py-2">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="note" items="${notes}">
                        <tr class="border-t">
                            <td class="px-4 py-2">${note.title}</td>
                            <td class="px-4 py-2">${note.content}</td>
                            <td class="px-4 py-2 space-x-2">
                                <a href="edit?id=${note.id}" class="text-white bg-yellow-500 px-2 py-1 rounded hover:bg-yellow-600">Edit</a>
<!--                                <a href="delete?id=${note.id}" class="text-white bg-red-500 px-2 py-1 rounded hover:bg-red-600">Delete</a>-->
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

    </body>
</html>

