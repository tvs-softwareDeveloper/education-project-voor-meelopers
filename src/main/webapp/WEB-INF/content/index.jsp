<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Event manager</title>
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5">
		<div class="d-flex justify-content-center">
			<button class="btn btn-lg btn-outline-primary mb-3"
				data-bs-toggle="modal" data-bs-target="#eventModal">
				Evenement aanmaken +</button>
		</div>

		<div class="row g-4 mt-4">
			<s:iterator value="events" var="event">
				<div class="col-12 col-md-6 col-lg-4 col-xl-3">
					<div
						class="card bg-light text-dark p-4 shadow-lg rounded-3 border border-1 border-dark">
						<h5 class="text-center fw-bold">
							<s:property value="#event.name" />
						</h5>
						<p class="text-center fs-5 mb-3">
							<i class="bi bi-calendar-event"></i> <span><s:property
									value='#event.date' /></span>
						</p>
						<div class="d-flex justify-content-center my-3"
							style="width: 100%; height: auto;">
							<img
								src="data:image/jpeg;base64,<s:property value='#event.image' />"
								alt="Event Image" class="img-fluid rounded-3"
								style="max-width: 100%; object-fit: cover;" />
						</div>
						<p class="text-end text-muted">
							<i class="bi bi-geo-alt"></i>
							<s:property value="#event.location" />
						</p>
					</div>
				</div>
			</s:iterator>
		</div>


	</div>

	<!-- Modal -->
	<div class="modal fade" id="eventModal" tabindex="-1"
		aria-labelledby="eventModalLabel" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="eventModalLabel">Nieuw Event</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<s:form action="AddEvent" method="post" theme="simple">
					<div class="modal-body">
						<div class="mb-3">
							<label for="eventName" class="form-label">Event Naam</label> <input
								type="text" name="event.name" class="form-control"
								id="eventName">

						</div>
						<div class="mb-3">
							<label for="eventDate" class="form-label">Datum</label> <input
								type="date" name="date" class="form-control"
								id="eventDate">

						</div>

						<div class="mb-3">
							<label for="imageInput" class="form-label">Afbeelding</label> <input
								type="file" id="imageInput" class="form-control"
								accept="image/*" onchange="convertToBase64()" required>
							<input type="hidden" name="event.image" id="imageBase64">
						</div>

						<div class="mb-3">
							<label for="eventLocation" class="form-label">Locatie</label> <input
								type="text" name="event.location" class="form-control"
								id="eventLocation">
						</div>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Sluiten</button>				
							<!-- Hier ontbreek code om een opsaan knop te tonen op de pagina. -->
							<!-- Maak hier een knop aan de de gegevens opslaat. -->
							<!-- Test de code -->
							
							
					</div>
				</s:form>

			</div>
		</div>
	</div>

	<script>
		function convertToBase64() {
			let fileInput = document.getElementById("imageInput");
			let file = fileInput.files[0];

			if (file) {
				let reader = new FileReader();
				reader.readAsDataURL(file);

				reader.onload = function() {
					let base64String = reader.result.split(',')[1]; // Extract base64 part
					if (base64String) {
						document.getElementById("imageBase64").value = base64String; // Set the hidden input value

						// Display the image
						let imageElement = document
								.getElementById("imageDisplay");
						imageElement.src = reader.result; // Set the src to the base64 string
					}
				};

				reader.onerror = function(error) {
					console.log("Error reading file: ", error);
				};
			}
		}
	</script>
</body>
</html>